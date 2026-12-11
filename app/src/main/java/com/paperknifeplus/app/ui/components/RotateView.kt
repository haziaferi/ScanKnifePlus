package com.paperknifeplus.app.ui.components

import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.RotateRight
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
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun RotateView(
    initialUri: Uri? = null,
    onBack: () -> Unit,
    onOpenPreview: (Uri, String, Int) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val outputs = rememberToolOutputs("rotate")
    val accentColor = MaterialTheme.colorScheme.primary

    var currentState by remember { mutableStateOf(ToolState.SELECTING) }
    var selectedUri by remember { mutableStateOf<Uri?>(null) }
    var sourceUri by remember { mutableStateOf<Uri?>(null) }
    var decryptedUri by remember { mutableStateOf<Uri?>(null) }
    var outputUri by remember { mutableStateOf<Uri?>(null) }
    var unlockPassword by remember { mutableStateOf("") }
    var pageRotations by remember { mutableStateOf<Map<Int, Int>>(emptyMap()) }
    var fileName by remember { mutableStateOf("") }
    var fileSize by remember { mutableStateOf("") }
    var pageCount by remember { mutableIntStateOf(0) }
    val check = rememberFileCheck()
    var processingTime by remember { mutableStateOf("") }
    var fileToUnlock by remember { mutableStateOf<String?>(null) }
    var unlockError by remember { mutableStateOf(false) }
    val showLoadingWarning = rememberLoadingWarning(check.running || currentState == ToolState.PROCESSING)

    fun dropDecryptedCopy() {
        deleteDecryptedCopy(context, decryptedUri)
        decryptedUri = null
    }
    DisposableEffect(Unit) { onDispose { deleteDecryptedCopy(context, decryptedUri) } }

    fun handleFileSelection(uri: Uri) {
        dropDecryptedCopy()
        selectedUri = uri
        sourceUri = uri
        unlockPassword = ""
        val details = getUriDetails(context, uri)
        fileName = details.name
        fileSize = details.size
        unlockError = false
        check.start {
            when (inspectPdf(context, uri)) {
                PdfAccess.Unreadable -> {
                    Toast.makeText(context, toolText(context, R.string.tool_unreadable), Toast.LENGTH_LONG).show()
                    selectedUri = null
                    currentState = ToolState.SELECTING
                }
                PdfAccess.Encrypted -> fileToUnlock = fileName
                PdfAccess.Open -> {
                    val count = getPageCount(context, uri, null)
                    pageCount = count
                    pageRotations = (0 until count).associateWith { 0 }
                    currentState = ToolState.CONFIGURING
                }
            }
        }
    }

    LaunchedEffect(initialUri) {
        initialUri?.let { handleFileSelection(it) }
    }

    val pickLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let { handleFileSelection(it) }
    }

    val saveLauncher = rememberSaveTarget("application/pdf") { uri ->
        val source = sourceUri
        if (uri == null || selectedUri == null || source == null) return@rememberSaveTarget
        currentState = ToolState.PROCESSING
        val startTime = System.currentTimeMillis()
        val rotations = pageRotations
        val password = unlockPassword
        scope.launch(Dispatchers.IO) {
            try {
                rotatePages(context, source, uri, password, rotations)
                val timeStr = formatElapsed(startTime)
                val outputName = getUriDetails(context, uri).name
                withContext(Dispatchers.Main) {
                    processingTime = timeStr
                    outputUri = uri
                    fileName = outputName
                    outputs.saved(uri, fileName, toolText(context, R.string.rotate_fixed_orientation), Icons.AutoMirrored.Filled.RotateRight, pageCount)
                    currentState = ToolState.SUCCESS
                }
            } catch (e: CancellationException) {
                deleteCreatedDocument(context, uri)
                throw e
            } catch (e: Throwable) {
                if (!isToolFailure(e)) throw e
                Log.w("RotateView", "Rotation failed", e)
                deleteCreatedDocument(context, uri)
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, toolFailureText(context, e), Toast.LENGTH_LONG).show()
                    currentState = ToolState.CONFIGURING
                }
            }
        }
    }

    Scaffold(
        topBar = {
            ToolScreenBar(currentState, stringResource(R.string.tool_rotate), stringResource(R.string.rotate_fix_document_orientation), processingTime, onBack)
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            if (check.running) {
                LoadingStateView(showLoadingWarning, stringResource(R.string.tool_preparing))
            } else {
                when (currentState) {
                    ToolState.SELECTING -> {
                        ToolEmptyState(
                            icon = Icons.AutoMirrored.Filled.RotateRight,
                            title = stringResource(R.string.rotate_rotate_any_pdf_document),
                            task = stringResource(R.string.tool_rotate_desc),
                            onChoose = { pickLauncher.launch("application/pdf") },
                            onOpenRecent = { handleFileSelection(it) }
                        )
                    }
                    ToolState.CONFIGURING -> {
                        ToolConfigLayout(
                            save = saveLauncher,
                            action = stringResource(R.string.action_save_pdf),
                            onAction = { saveLauncher.launch(outputFileName(pdfBaseName(fileName) + "-rotated", "pdf")) },
                            // Nothing to save until a page is turned (SPEC:R144).
                            actionEnabled = pageRotations.values.any { it != 0 },
                            scroll = false
                        ) {
                            // The file card and the choices scroll with the pages, so no text size squeezes the grid out (SPEC:R71).
                            UnifiedPdfPreview(
                                uri = selectedUri!!,
                                fileName = fileName,
                                pageCount = pageCount,
                                mode = PreviewMode.ROTATE,
                                password = null,
                                accentColor = accentColor,
                                pageRotations = pageRotations,
                                disableLightbox = true, // By product request: tapping a page rotates it instead.
                                onRotatePage = { index ->
                                    val current = pageRotations[index] ?: 0
                                    pageRotations = pageRotations + (index to (current + 90) % 360)
                                }
                            ) {
                                ToolFileCard(
                                    uri = selectedUri!!,
                                    password = null,
                                    name = fileName,
                                    details = pluralStringResource(R.plurals.tool_file_details, pageCount, fileSize, pageCount),
                                    onChange = { dropDecryptedCopy(); selectedUri = null; pageRotations = emptyMap(); currentState = ToolState.SELECTING },
                                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp),
                                    // Only a file that needs an open password is unlocked with one, and the saved copy keeps it.
                                    keepsPassword = unlockPassword.isNotEmpty()
                                )
                                Column(Modifier.padding(horizontal = 20.dp)) {
                                    ToolStatusRow(
                                        stringResource(R.string.rotate_pages_modified, pageRotations.values.count { it != 0 }, pageCount),
                                        Modifier.fillMaxWidth().padding(vertical = 12.dp)
                                    ) {
                                        TextButton(onClick = {
                                            pageRotations = (0 until pageCount).associateWith { idx -> ((pageRotations[idx] ?: 0) + 90) % 360 }
                                        }) {
                                            Icon(Icons.AutoMirrored.Filled.RotateRight, null, modifier = Modifier.size(16.dp), tint = accentColor)
                                            Spacer(Modifier.width(8.dp))
                                            Text(stringResource(R.string.rotate_rotate_all_90), style = MaterialTheme.typography.labelLarge, color = accentColor)
                                        }
                                    }

                                    Surface(
                                        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                                        color = accentColor.copy(alpha = 0.05f),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Center
                                        ) {
                                            Icon(Icons.Filled.Info, null, tint = accentColor, modifier = Modifier.size(14.dp))
                                            Spacer(Modifier.width(8.dp))
                                            Text(
                                                stringResource(R.string.rotate_tap_page),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = accentColor
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ToolState.PROCESSING -> {
                        ProcessingStateView(
                            uri = selectedUri,
                            text = stringResource(R.string.rotate_applying_rotations_to_document),
                            current = 0,
                            total = 0,
                            showWarning = showLoadingWarning
                        )
                    }
                    ToolState.SUCCESS -> {
                        SuccessView(
                            message = pluralStringResource(R.plurals.rotate_rotate_complete, pageRotations.values.count { it != 0 }),
                            subMessage = stringResource(R.string.rotate_orientation_updated_successfully),
                            result = outputUri?.let { ToolResult(it, fileName, password = unlockPassword.ifEmpty { null }) },
                            onDone = onBack,
                            onProcessMore = {
                                dropDecryptedCopy()
                                selectedUri = null
                                outputUri = null
                                unlockPassword = ""
                                pageRotations = emptyMap()
                                currentState = ToolState.SELECTING
                            },
                            onOpen = { outputUri?.let { uri -> onOpenPreview(uri, fileName, pageCount) } },
                            keepsPassword = unlockPassword.isNotEmpty()
                        )
                    }
                }
            }

            if (fileToUnlock != null) {
                // Cancel, Back, and a file that cannot be read close the prompt and go back to choosing a file.
                fun closePrompt() {
                    fileToUnlock = null
                    unlockError = false
                    selectedUri = null
                    currentState = ToolState.SELECTING
                }
                LockedFilePrompt(
                    fileName = fileToUnlock!!,
                    onDismiss = { check.stop(); closePrompt() },
                    onUnlocked = { pass ->
                        val source = selectedUri
                        if (source != null) {
                            check.start {
                                // Decrypted once to a cache copy, so page previews can use the fast native renderer.
                                val decrypted = decryptToCache(context, source, pass)
                                decrypted.resolve(context, onWrongPassword = { unlockError = true }, onUnreadable = { closePrompt() }) { copy ->
                                    decryptedUri = copy.uri
                                    unlockPassword = pass
                                    selectedUri = copy.uri
                                    pageCount = copy.pageCount
                                    pageRotations = (0 until copy.pageCount).associateWith { 0 }
                                    currentState = ToolState.CONFIGURING
                                    fileToUnlock = null
                                }
                            }
                        }
                    },
                    isError = unlockError,
                    accentColor = accentColor,
                    isLoading = check.running
                )
            }
        }
    }
}
