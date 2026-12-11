package com.paperknifeplus.app.ui.components

import android.content.Context
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivityResultRegistryOwner
import androidx.activity.result.ActivityResultRegistry
import androidx.activity.result.ActivityResultRegistryOwner
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.performClick
import androidx.core.app.ActivityOptionsCompat
import androidx.test.core.app.ApplicationProvider
import com.paperknifeplus.app.testing.ComposeSnapshotPump
import com.paperknifeplus.app.testing.TestPdfs
import com.tom_roush.pdfbox.android.PDFBoxResourceLoader
import com.tom_roush.pdfbox.pdmodel.PDDocument
import com.tom_roush.pdfbox.pdmodel.PDPage
import com.tom_roush.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageFitDestination
import com.tom_roush.pdfbox.pdmodel.interactive.documentnavigation.outline.PDDocumentOutline
import com.tom_roush.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode
import java.io.ByteArrayOutputStream
import java.io.File

/**
 * Bookmarks' Done headline names the commit that ran (SPEC:R132): Save PDF or Extract pages. After Extract pages the line under it gives
 * the new file's page count (SPEC:R85).
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class BookmarksDoneTest {
    @get:Rule(order = 0)
    val pump = ComposeSnapshotPump()

    @get:Rule(order = 1)
    val rule = createAndroidComposeRule<ComponentActivity>()

    private val context: Context = ApplicationProvider.getApplicationContext()

    @Before
    fun setUp() = PDFBoxResourceLoader.init(context)

    /** [pages] pages, the first [titles].size each with one bookmark on it named by [titles]. */
    private fun outlined(titles: List<String>, pages: Int = titles.size): ByteArray = PDDocument().use { doc ->
        repeat(pages) { doc.addPage(PDPage()) }
        val outline = PDDocumentOutline()
        doc.documentCatalog.documentOutline = outline
        titles.forEachIndexed { index, name ->
            outline.addLast(PDOutlineItem().apply { title = name; destination = PDPageFitDestination().apply { page = doc.getPage(index) } })
        }
        ByteArrayOutputStream().also { doc.save(it) }.toByteArray()
    }

    /** A picker that hands back [source] when a file is chosen, and in which the user saves to [saved]. */
    private fun pickers(source: Uri, saved: Uri) = object : ActivityResultRegistryOwner {
        override val activityResultRegistry = object : ActivityResultRegistry() {
            override fun <I, O> onLaunch(requestCode: Int, contract: ActivityResultContract<I, O>, input: I, options: ActivityOptionsCompat?) {
                when (contract) {
                    is ActivityResultContracts.CreateDocument -> dispatchResult(requestCode, saved)
                    is ActivityResultContracts.GetContent -> dispatchResult(requestCode, source)
                }
            }
        }
    }

    private fun waitFor(text: String) = rule.waitUntil(30_000) { rule.onAllNodes(hasText(text)).fetchSemanticsNodes().isNotEmpty() }

    private fun click(label: String) = rule.onNode(hasText(label) and hasClickAction()).performClick()

    /** Opens a file of [pages] pages whose first pages carry [titles] in Bookmarks, and runs the commit [label]. */
    private fun commit(label: String, name: String, titles: List<String> = listOf("Intro"), pages: Int = titles.size) {
        val source = TestPdfs.write(context.cacheDir, outlined(titles, pages), "bookmarks-$name.pdf")
        val output = File(context.cacheDir, "bookmarks-$name-out.pdf").apply { delete() }
        rule.setContent {
            CompositionLocalProvider(LocalActivityResultRegistryOwner provides pickers(source, Uri.fromFile(output))) {
                BookmarksView(initialUri = source, onBack = {}, onOpenPreview = { _, _, _ -> })
            }
        }
        waitFor(titles.first())
        click(label)
    }

    @Test
    fun `Save PDF reads Bookmarks saved`() {
        commit("Save PDF", "save")
        waitFor("Bookmarks saved")
    }

    @Test
    fun `Extract pages of one page reads Page extracted and 1 page`() {
        commit("Extract pages", "extract")
        waitFor("Page extracted")
        rule.onNode(hasText("1 page")).assertExists()
        rule.onNode(hasText("Bookmarks saved")).assertDoesNotExist()
        rule.onNode(hasText("Document updated successfully")).assertDoesNotExist()
    }

    @Test
    fun `Extract pages of two of three pages reads Pages extracted and the new file's 2 pages`() {
        commit("Extract pages", "extract-two", listOf("Intro", "Outro"), pages = 3)
        waitFor("Pages extracted")
        rule.onNode(hasText("2 pages")).assertExists()
        rule.onNode(hasText("3 pages")).assertDoesNotExist()
    }

    @Test
    fun `Save PDF after Extract pages and Process more reads Bookmarks saved`() {
        commit("Extract pages", "again")
        waitFor("Page extracted")
        click("Process more files")
        waitFor("Choose PDF")
        click("Choose PDF")
        waitFor("Intro")
        click("Save PDF")
        waitFor("Bookmarks saved")
        rule.onNode(hasText("Document updated successfully")).assertExists()
        rule.onNode(hasText("Page extracted")).assertDoesNotExist()
    }
}
