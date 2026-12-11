package com.paperknifeplus.app.ui.components

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.paperknifeplus.app.R
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * The twelve count strings that put a number before a noun read in the singular for one and in the plural otherwise, in English and
 * Italian; two of them are SPEC:R83's PDF to image and Image to PDF commit labels. Rotate's status line counts by the document's
 * pages, its second number.
 */
@RunWith(RobolectricTestRunner::class)
class PluralCountsTest {
    private val context: Context = ApplicationProvider.getApplicationContext()

    private fun text(id: Int, count: Int, vararg more: Any) = context.resources.getQuantityString(id, count, count, *more)

    private fun assertForms(id: Int, one: String, three: String, vararg more: Any) {
        assertEquals(one, text(id, 1, *more))
        assertEquals(three, text(id, 3, *more))
    }

    @Test
    fun `English counts`() {
        assertForms(R.plurals.img2pdf_create_pdf_from_images, "Create PDF from 1 image", "Create PDF from 3 images")
        assertForms(R.plurals.pdf2img_convert_pages_to, "Convert 1 page to PNG", "Convert 3 pages to PNG", "PNG")
        assertForms(R.plurals.pdf2img_pages_saved_to_zip, "1 page saved to ZIP", "3 pages saved to ZIP")
        assertForms(R.plurals.pdf2zip_individual_pages_saved_to_zip, "1 page saved to ZIP", "3 individual pages saved to ZIP")
        assertForms(R.plurals.img2pdf_images_selected, "1 image selected", "3 images selected")
        assertForms(R.plurals.bookmarks_bookmarks, "1 bookmark", "3 bookmarks")
        assertForms(R.plurals.reader_of_pages, "of 1 page", "of 3 pages")
        assertForms(R.plurals.rearrange_pages_tap_to_select, "1 page • tap to select", "3 pages • tap to select")
        assertForms(R.plurals.pdf2text_characters_found, "1 character found", "3 characters found")
        assertForms(R.plurals.pdf2text_chars, "1 char", "3 chars")
        assertForms(
            R.plurals.grayscale_colors_removed_pages_could_only,
            "Colors removed; 1 page could only be converted as an image",
            "Colors removed; 3 pages could only be converted as images"
        )
        assertRotate("0 / 1 page modified", "1 / 3 pages modified")
    }

    private fun assertRotate(oneOfOne: String, oneOfThree: String) {
        assertEquals(oneOfOne, context.resources.getQuantityString(R.plurals.rotate_pages_modified, 1, 0, 1))
        assertEquals(oneOfThree, context.resources.getQuantityString(R.plurals.rotate_pages_modified, 3, 1, 3))
    }

    @Test
    @Config(qualifiers = "it")
    fun `Italian counts`() {
        assertForms(R.plurals.img2pdf_create_pdf_from_images, "Crea un PDF da 1 immagine", "Crea un PDF da 3 immagini")
        assertForms(R.plurals.pdf2img_convert_pages_to, "Converti 1 pagina in PNG", "Converti 3 pagine in PNG", "PNG")
        assertForms(R.plurals.pdf2img_pages_saved_to_zip, "1 pagina salvata nello ZIP", "3 pagine salvate nello ZIP")
        assertForms(R.plurals.pdf2zip_individual_pages_saved_to_zip, "1 pagina salvata nello ZIP", "3 pagine singole salvate nello ZIP")
        assertForms(R.plurals.img2pdf_images_selected, "1 immagine selezionata", "3 immagini selezionate")
        assertForms(R.plurals.bookmarks_bookmarks, "1 segnalibro", "3 segnalibri")
        assertForms(R.plurals.reader_of_pages, "di 1 pagina", "di 3 pagine")
        assertForms(R.plurals.rearrange_pages_tap_to_select, "1 pagina • tocca per selezionare", "3 pagine • tocca per selezionare")
        assertForms(R.plurals.pdf2text_characters_found, "1 carattere trovato", "3 caratteri trovati")
        assertForms(R.plurals.pdf2text_chars, "1 carattere", "3 caratteri")
        assertForms(
            R.plurals.grayscale_colors_removed_pages_could_only,
            "Colori rimossi; 1 pagina è stata convertita solo come immagine",
            "Colori rimossi; 3 pagine sono state convertite solo come immagini"
        )
        assertRotate("0 / 1 pagina modificata", "1 / 3 pagine modificate")
    }
}
