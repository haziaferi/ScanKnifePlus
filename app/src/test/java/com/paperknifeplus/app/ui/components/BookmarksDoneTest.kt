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

/** Bookmarks' Done headline names the commit that ran (SPEC:R132): Save PDF or Extract pages. */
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

    /** One page with one bookmark on it. */
    private fun outlined(): ByteArray = PDDocument().use { doc ->
        doc.addPage(PDPage())
        val outline = PDDocumentOutline()
        doc.documentCatalog.documentOutline = outline
        outline.addLast(PDOutlineItem().apply { title = "Intro"; destination = PDPageFitDestination().apply { page = doc.getPage(0) } })
        ByteArrayOutputStream().also { doc.save(it) }.toByteArray()
    }

    /** A save picker the user picks [saved] in. */
    private fun savingTo(saved: Uri) = object : ActivityResultRegistryOwner {
        override val activityResultRegistry = object : ActivityResultRegistry() {
            override fun <I, O> onLaunch(requestCode: Int, contract: ActivityResultContract<I, O>, input: I, options: ActivityOptionsCompat?) {
                if (contract is ActivityResultContracts.CreateDocument) dispatchResult(requestCode, saved)
            }
        }
    }

    private fun waitFor(text: String) = rule.waitUntil(30_000) { rule.onAllNodes(hasText(text)).fetchSemanticsNodes().isNotEmpty() }

    private fun commit(label: String, name: String) {
        val source = TestPdfs.write(context.cacheDir, outlined(), "bookmarks-$name.pdf")
        val output = File(context.cacheDir, "bookmarks-$name-out.pdf").apply { delete() }
        rule.setContent {
            CompositionLocalProvider(LocalActivityResultRegistryOwner provides savingTo(Uri.fromFile(output))) {
                BookmarksView(initialUri = source, onBack = {}, onOpenPreview = { _, _, _ -> })
            }
        }
        waitFor("Intro")
        rule.onNode(hasText(label) and hasClickAction()).performClick()
    }

    @Test
    fun `Save PDF reads Bookmarks saved`() {
        commit("Save PDF", "save")
        waitFor("Bookmarks saved")
    }

    @Test
    fun `Extract pages of one page reads Page extracted`() {
        commit("Extract pages", "extract")
        waitFor("Page extracted")
        rule.onNode(hasText("Bookmarks saved")).assertDoesNotExist()
    }
}
