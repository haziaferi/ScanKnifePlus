package com.paperknifeplus.app.ui.components

import android.content.Context
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.paperknifeplus.app.R
import com.paperknifeplus.app.ui.theme.TargetStep
import com.tom_roush.pdfbox.pdmodel.PDDocument
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun BookmarksView(
    initialUri: Uri? = null,
    onBack: () -> Unit,
    onOpenPreview: (Uri, String, Int) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val outputs = rememberToolOutputs("bookmarks")
    val accentColor = MaterialTheme.colorScheme.primary

    var currentState by remember { mutableStateOf(ToolState.SELECTING) }
    var selectedUri by remember { mutableStateOf<Uri?>(null) }
    var outputUri by remember { mutableStateOf<Uri?>(null) }
    var fileName by remember { mutableStateOf("") }
    var fileSize by remember { mutableStateOf("") }
    var pageCount by remember { mutableIntStateOf(0) }
    var outputPageCount by remember { mutableIntStateOf(0) }
    val check = rememberFileCheck()
    var processingTime by remember { mutableStateOf("") }
    var unlockPassword by remember { mutableStateOf("") }
    var fileToUnlock by remember { mutableStateOf<String?>(null) }
    var unlockError by remember { mutableStateOf(false) }

    var bookmarks by remember { mutableStateOf<List<Bookmark>>(emptyList()) }
    var showAddDialog by remember { mutableStateOf(false) }
    // Extract pages and Save PDF share the Done screen; its headline names the commit that ran (SPEC:R132).
    var extracted by remember { mutableStateOf(false) }

    fun reset() {
        selectedUri = null
        unlockPassword = ""
        bookmarks = emptyList()
        currentState = ToolState.SELECTING
    }

    /**
     * Reads the outline with [pass]: none for a file that opens without one, else the one typed in the prompt, which says when it is
     * incorrect. A file that cannot be read is reported and resets.
     */
    suspend fun extractBookmarks(uri: Uri, pass: String?) {
        loadOutline(context, uri, pass).resolve(
            context,
            onWrongPassword = { unlockError = true },
            onUnreadable = { fileToUnlock = null; unlockError = false; reset() }
        ) { outline ->
            bookmarks = outline.bookmarks
            pageCount = outline.pageCount
            unlockPassword = pass.orEmpty()
            currentState = ToolState.CONFIGURING
            fileToUnlock = null
        }
    }

    fun handleFileSelection(uri: Uri) {
        selectedUri = uri
        val details = getUriDetails(context, uri)
        fileName = details.name
        fileSize = details.size
        unlockPassword = ""
        unlockError = false
        check.start {
            // Files that open without a password (owner-password-only ones too) are read directly; the others ask for one.
            when (inspectPdf(context, uri)) {
                PdfAccess.Unreadable -> {
                    Toast.makeText(context, toolText(context, R.string.tool_unreadable), Toast.LENGTH_LONG).show()
                    selectedUri = null
                    currentState = ToolState.SELECTING
                }
                PdfAccess.Encrypted -> fileToUnlock = fileName
                PdfAccess.Open -> extractBookmarks(uri, null)
            }
        }
    }

    val pickLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let { handleFileSelection(it) }
    }

    /** Runs [write] from the source, opened with its password, into [saveUri], then records the result as [summary]. */
    fun save(saveUri: Uri, summary: (Int) -> String, write: (source: Uri, password: String) -> Unit) {
        val source = selectedUri ?: return
        val password = unlockPassword
        currentState = ToolState.PROCESSING
        val startTime = System.currentTimeMillis()
        scope.launch(Dispatchers.IO) {
            try {
                write(source, password)
                val timeStr = formatElapsed(startTime)
                val outputName = getUriDetails(context, saveUri).name
                val finalCount = getPageCount(context, saveUri, null)
                withContext(Dispatchers.Main) {
                    processingTime = timeStr
                    outputUri = saveUri
                    fileName = outputName
                    outputPageCount = finalCount
                    outputs.saved(saveUri, outputName, summary(finalCount), Icons.Filled.BookmarkBorder, finalCount)
                    currentState = ToolState.SUCCESS
                }
            } catch (e: CancellationException) {
                deleteCreatedDocument(context, saveUri)
                throw e
            } catch (e: Throwable) {
                if (!isToolFailure(e)) throw e
                Log.w("BookmarksView", "Saving failed", e)
                deleteCreatedDocument(context, saveUri)
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, toolFailureText(context, e), Toast.LENGTH_LONG).show()
                    currentState = ToolState.CONFIGURING
                }
            }
        }
    }

    val extractLauncher = rememberSaveTarget("application/pdf") { uri ->
        val marked = bookmarks
        extracted = true
        if (uri != null) save(uri, { toolText(context, R.string.bookmarks_pages_extracted, it) }) { source, password ->
            extractBookmarkedPages(context, source, password, uri, marked)
        }
    }

    val saveLauncher = rememberSaveTarget("application/pdf") { uri ->
        val edited = bookmarks
        extracted = false
        if (uri != null) save(uri, { context.resources.getQuantityString(R.plurals.bookmarks_bookmarks, edited.size, edited.size) }) { source, password ->
            rewritePdf(context, source, password, uri) { applyOutline(it, edited) }
        }
    }

    LaunchedEffect(initialUri) {
        initialUri?.let { handleFileSelection(it) }
    }

    Scaffold(
        topBar = {
            ToolScreenBar(currentState, stringResource(R.string.tool_bookmarks), stringResource(R.string.bookmarks_edit_document_navigation), processingTime, onBack)
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            if (check.running) {
                LoadingStateView(false, stringResource(R.string.bookmarks_reading_outlines))
            } else {
                when (currentState) {
                    ToolState.SELECTING -> {
                        ToolEmptyState(
                            icon = Icons.Filled.BookmarkBorder,
                            title = stringResource(R.string.bookmarks_manage_pdf_bookmarks),
                            task = stringResource(R.string.tool_bookmarks_desc),
                            onChoose = { pickLauncher.launch("application/pdf") },
                            onOpenRecent = { handleFileSelection(it) }
                        )
                    }
                    ToolState.CONFIGURING -> {
                        ToolConfigLayout(
                            save = saveLauncher,
                            action = stringResource(R.string.action_save_pdf),
                            onAction = { saveLauncher.launch(outputFileName(pdfBaseName(fileName) + "-nav", "pdf")) },
                            scroll = false,
                            // Only bookmarks that lead to a page give Extract pages something to write (SPEC:R145).
                            secondary = ToolAction(stringResource(R.string.bookmarks_extract_pages), enabled = bookmarks.any { it.pageIndex in 0 until pageCount }) {
                                extractLauncher.launch(outputFileName(pdfBaseName(fileName) + "-extract", "pdf"))
                            }
                        ) {
                            ToolFileCard(
                                uri = selectedUri!!,
                                password = unlockPassword.ifEmpty { null },
                                name = fileName,
                                details = pluralStringResource(R.plurals.tool_file_details, pageCount, fileSize, pageCount),
                                onChange = ::reset,
                                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp)
                            )
                            Column(Modifier.weight(1f).padding(horizontal = 20.dp)) {
                                Row(Modifier.fillMaxWidth().padding(vertical = 12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    ToolStatusText(pluralStringResource(R.plurals.bookmarks_bookmarks, bookmarks.size, bookmarks.size))
                                    Button(onClick = { showAddDialog = true }, shape = RoundedCornerShape(12.dp), modifier = Modifier.heightIn(min = TargetStep.ACT.drawn)) {
                                        Icon(Icons.Filled.Add, null, modifier = Modifier.size(20.dp))
                                        Spacer(Modifier.width(8.dp))
                                        Text(stringResource(R.string.action_add), style = MaterialTheme.typography.labelLarge)
                                    }
                                }

                                if (bookmarks.isEmpty()) {
                                    Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                                        Text(stringResource(R.string.bookmarks_no_bookmarks_found), color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
                                    }
                                } else {
                                    LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        itemsIndexed(bookmarks) { index, bm ->
                                            Surface(
                                                modifier = Modifier.fillMaxWidth(),
                                                shape = RoundedCornerShape(16.dp),
                                                color = MaterialTheme.colorScheme.surface,
                                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                                            ) {
                                                Row(Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                                                    Icon(Icons.Filled.Bookmark, null, tint = MaterialTheme.colorScheme.onSurface, modifier = Modifier.size(20.dp))
                                                    Spacer(Modifier.width(16.dp))
                                                    Column(Modifier.weight(1f)) {
                                                        Text(bm.title, style = MaterialTheme.typography.titleSmall)
                                                        Text(bm.pageIndex?.let { stringResource(R.string.tool_page_n, it + 1) } ?: stringResource(R.string.bookmarks_no_page), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                                    }
                                                    IconButton(onClick = { bookmarks = bookmarks.withoutBranch(index) }) {
                                                        Icon(Icons.Filled.Delete, stringResource(R.string.action_delete_named, bm.title), tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(20.dp))
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ToolState.PROCESSING -> {
                        ProcessingStateView(
                            uri = selectedUri,
                            password = unlockPassword.ifEmpty { null },
                            text = stringResource(R.string.bookmarks_updating_document),
                            current = 0,
                            total = 0,
                            showWarning = false
                        )
                    }
                    ToolState.SUCCESS -> {
                        SuccessView(
                            message = if (extracted) pluralStringResource(R.plurals.split_split_complete, outputPageCount)
                                else stringResource(R.string.bookmarks_task_complete),
                            // Extract pages makes a new file, so the line gives its page count (SPEC:R85).
                            subMessage = if (extracted) pluralStringResource(R.plurals.scan_pages, outputPageCount, outputPageCount)
                                else stringResource(R.string.bookmarks_document_updated_successfully),
                            result = outputUri?.let { ToolResult(it, fileName) },
                            onDone = onBack,
                            onProcessMore = ::reset,
                            onOpen = { outputUri?.let { uri -> onOpenPreview(uri, fileName, outputPageCount) } }
                        )
                    }
                }
            }

            if (fileToUnlock != null) {
                LockedFilePrompt(
                    fileName = fileToUnlock!!,
                    onDismiss = { check.stop(); fileToUnlock = null; unlockError = false; reset() },
                    onUnlocked = { pass ->
                        val source = selectedUri
                        if (source != null) {
                            check.start { extractBookmarks(source, pass) }
                        }
                    },
                    isError = unlockError,
                    accentColor = accentColor,
                    isLoading = check.running
                )
            }
        }
    }

    if (showAddDialog) {
        var title by remember { mutableStateOf("") }
        var pageNum by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { DialogTitle(stringResource(R.string.bookmarks_add_bookmark)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text(stringResource(R.string.tool_field_title)) }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = pageNum, onValueChange = { if (it.all { c -> c.isDigit() }) pageNum = it }, label = { Text(stringResource(R.string.bookmarks_page_range, pageCount)) }, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                DialogButtons {
                    DialogButton(stringResource(R.string.action_add), kind = DialogButtonKind.COMMIT) {
                        val p = pageNum.toIntOrNull()?.let { it - 1 }
                        if (title.isNotBlank() && p != null && p in 0 until pageCount) {
                            bookmarks = bookmarks + Bookmark(title, p)
                            showAddDialog = false
                        }
                    }
                }
            }
        )
    }
}

/**
 * Writes the pages of [source] (opened with [password] through temp files, [withPdf]) that [bookmarks] lead to, once each and in page
 * order, to [output] as a new document without encryption, as Bookmarks' Extract pages saves. Blocking; throws on failure.
 */
internal fun extractBookmarkedPages(context: Context, source: Uri, password: String, output: Uri, bookmarks: List<Bookmark>) {
    withPdf(context, source, password) { document ->
        val pages = bookmarks.mapNotNull { it.pageIndex }.distinct().sorted().filter { it < document.numberOfPages }
        PDDocument().use { target ->
            target.appendPagesFrom(pages.map { document.getPage(it) })
            saveAndFlush(context, target, output)
        }
    }
}
