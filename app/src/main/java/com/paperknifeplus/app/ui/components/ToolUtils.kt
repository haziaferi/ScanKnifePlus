package com.paperknifeplus.app.ui.components

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.provider.OpenableColumns
import android.util.Log
import androidx.core.content.edit
import androidx.core.graphics.createBitmap
import androidx.core.graphics.scale
import androidx.exifinterface.media.ExifInterface
import com.haziaferi.scanknifeplus.scan.capture.ImageCodec
import com.haziaferi.scanknifeplus.scan.capture.ImageSource
import com.haziaferi.scanknifeplus.storage.SavedFiles
import com.paperknifeplus.app.R
import com.paperknifeplus.app.data.image.PdDocumentPool
import com.paperknifeplus.app.ui.theme.AppPalette
import com.paperknifeplus.app.ui.theme.ThemeMode
import com.tom_roush.pdfbox.cos.COSName
import com.tom_roush.pdfbox.cos.COSStream
import com.tom_roush.pdfbox.io.MemoryUsageSetting
import com.tom_roush.pdfbox.pdmodel.PDDocument
import com.tom_roush.pdfbox.pdmodel.PDPage
import com.tom_roush.pdfbox.pdmodel.PDPageContentStream
import com.tom_roush.pdfbox.pdmodel.PDResources
import com.tom_roush.pdfbox.pdmodel.common.PDRectangle
import com.tom_roush.pdfbox.pdmodel.common.PDStream
import com.tom_roush.pdfbox.pdmodel.graphics.form.PDFormXObject
import com.tom_roush.pdfbox.pdmodel.graphics.image.JPEGFactory
import com.tom_roush.pdfbox.pdmodel.graphics.image.LosslessFactory
import com.tom_roush.pdfbox.pdmodel.graphics.image.PDImageXObject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream
import java.util.IdentityHashMap
import java.util.Locale
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

private const val TAG = "ToolUtils"

data class UriDetails(
    val name: String,
    val size: String,
    val sizeBytes: Long = 0
)

data class PdfLink(
    val pageIndex: Int,
    val rect: PDRectangle,
    val url: String
)

object PreferencesManager {
    fun setDefaultAuthor(context: Context, name: String) {
        val prefs = context.getSharedPreferences("pk_prefs", Context.MODE_PRIVATE)
        prefs.edit { putString("default_author", name) }
    }
    fun getDefaultAuthor(context: Context): String {
        val prefs = context.getSharedPreferences("pk_prefs", Context.MODE_PRIVATE)
        return prefs.getString("default_author", "") ?: ""
    }

    fun setTheme(context: Context, mode: Int) {
        val prefs = context.getSharedPreferences("pk_prefs", Context.MODE_PRIVATE)
        prefs.edit { putInt("theme_mode", mode) }
    }
    /** The stored [ThemeMode.stored] value: 0 System, 1 Light, 2 OLED. */
    fun getTheme(context: Context): Int {
        val prefs = context.getSharedPreferences("pk_prefs", Context.MODE_PRIVATE)
        return prefs.getInt("theme_mode", ThemeMode.SYSTEM.stored)
    }

    fun setPalette(context: Context, palette: AppPalette) {
        val prefs = context.getSharedPreferences("pk_prefs", Context.MODE_PRIVATE)
        prefs.edit { putString("palette", palette.storageName) }
    }
    /** The chosen palette; Still Water when none was chosen or the stored name is unknown. */
    fun getPalette(context: Context): AppPalette {
        val prefs = context.getSharedPreferences("pk_prefs", Context.MODE_PRIVATE)
        return AppPalette.fromStorageName(prefs.getString("palette", null))
    }

    /** Keeps the tip of the tool whose catalog id is [toolId] [closed], or shows it again (SPEC:R81). */
    fun setTipClosed(context: Context, toolId: String, closed: Boolean) {
        val prefs = context.getSharedPreferences("pk_prefs", Context.MODE_PRIVATE)
        prefs.edit { putBoolean("tip_closed_$toolId", closed) }
    }

    /** Whether the tip of the tool whose catalog id is [toolId] was closed; it stays closed until the top bar's (i) brings it back (SPEC:R81). */
    fun isTipClosed(context: Context, toolId: String): Boolean {
        val prefs = context.getSharedPreferences("pk_prefs", Context.MODE_PRIVATE)
        return prefs.getBoolean("tip_closed_$toolId", false)
    }

    /** Keeps that the user has touched and held a page miniature, so the page grids stop showing the hint (SPEC:R79). */
    fun setPageHoldUsed(context: Context) {
        val prefs = context.getSharedPreferences("pk_prefs", Context.MODE_PRIVATE)
        prefs.edit { putBoolean("page_hold_used", true) }
    }

    /** Whether the user has touched and held a page miniature, or used its TalkBack action, on any screen. */
    fun isPageHoldUsed(context: Context): Boolean {
        val prefs = context.getSharedPreferences("pk_prefs", Context.MODE_PRIVATE)
        return prefs.getBoolean("page_hold_used", false)
    }
}

object LayoutMath {
    fun getFitRect(containerWidth: Float, containerHeight: Float, pageRatio: Float): android.graphics.RectF {
        val containerRatio = containerWidth / containerHeight
        return if (pageRatio > containerRatio) {
            val h = containerWidth / pageRatio
            val top = (containerHeight - h) / 2
            android.graphics.RectF(0f, top, containerWidth, top + h)
        } else {
            val w = containerHeight * pageRatio
            val left = (containerWidth - w) / 2
            android.graphics.RectF(left, 0f, left + w, containerHeight)
        }
    }
}

/** Reusable page bitmaps by size, so scrolling through thumbnails allocates less. Thread-safe. */
object BitmapPool {
    private val pool = mutableMapOf<Triple<Int, Int, Bitmap.Config>, MutableList<Bitmap>>()
    private val maxPoolCount: Int by lazy {
        val memoryClass = (Runtime.getRuntime().maxMemory() / (1024 * 1024)).toInt()
        if (memoryClass > 512) 24 else 8
    }
    private var currentCount = 0

    fun get(width: Int, height: Int, config: Bitmap.Config): Bitmap {
        synchronized(this) {
            val key = Triple(width, height, config)
            val list = pool[key]
            if (list != null && list.isNotEmpty()) {
                val bitmap = list.removeAt(list.size - 1)
                currentCount--
                return bitmap
            }
        }
        return createBitmap(width, height, config)
    }

    fun put(bitmap: Bitmap) {
        if (!bitmap.isMutable) return
        val config = bitmap.config ?: return
        synchronized(this) {
            if (currentCount >= maxPoolCount) {
                val randomKey = pool.keys.firstOrNull() ?: return
                pool[randomKey]?.removeFirstOrNull()?.recycle()
                currentCount--
            }
            val key = Triple(bitmap.width, bitmap.height, config)
            pool.getOrPut(key) { mutableListOf() }.add(bitmap)
            currentCount++
        }
    }
}

/** The name and size of the file at [uri]: read from the file for one kept in the app, else as its provider reports them. Blocking. */
@SuppressLint("Range")
fun getUriDetails(context: Context, uri: Uri): UriDetails {
    SavedFiles.of(context).fileOf(uri)?.let { file ->
        val length = file.length()
        return UriDetails(file.name, formatSize(length), length)
    }
    var name = "Document.pdf"
    var size = context.getString(R.string.tool_unknown_size)
    var bytes: Long = 0

    try {
        context.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
            if (cursor.moveToFirst()) {
                val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                val sizeIndex = cursor.getColumnIndex(OpenableColumns.SIZE)

                if (nameIndex != -1) {
                    val rawName = cursor.getString(nameIndex)
                    if (rawName != null) name = rawName
                }
                if (sizeIndex != -1) {
                    bytes = cursor.getLong(sizeIndex)
                    size = formatSize(bytes)
                }
            }
        }
    } catch (e: Exception) {
        uri.lastPathSegment?.let { name = it }
    }

    if (!name.contains(".")) name += ".pdf"
    return UriDetails(name, size, bytes)
}

fun formatSize(bytes: Long): String {
    if (bytes <= 0) return "0 B"
    val units = arrayOf("B", "KB", "MB", "GB", "TB")
    val digitGroups = (Math.log10(bytes.toDouble()) / Math.log10(1024.0)).toInt()
    return String.format(Locale.getDefault(), "%.1f %s", bytes / Math.pow(1024.0, digitGroups.toDouble()), units[digitGroups])
}

/** The page count of [uri] opened with [password], read through the shared document pool; 0 if it cannot be opened, also for lack of memory. */
suspend fun getPageCount(context: Context, uri: Uri, password: String?): Int = try {
    PdDocumentPool.withDocument(context, uri, password) { it.numberOfPages }
} catch (e: CancellationException) {
    throw e
} catch (e: Exception) {
    Log.w(TAG, "Cannot count the pages of $uri", e)
    0
} catch (e: OutOfMemoryError) {
    Log.w(TAG, "Out of memory counting the pages of $uri", e)
    0
}

/**
 * Writes a gray copy of [inputUri], a file that opens without a password (Grayscale works on the decrypted copy of one that needs it), to
 * [outputUri] with [GrayscaleConverter], which keeps text, links, forms, outline and metadata; returns how many pages could only be stored as
 * images. The copy is not encrypted. Pages are buffered in temp files ([withPdf]).
 */
suspend fun performGrayscaleRewrite(context: Context, inputUri: Uri, outputUri: Uri, onProgress: (Int, Int) -> Unit): Int =
    withContext(Dispatchers.IO) {
        withPdf(context, inputUri, null) { document ->
            val encrypted = document.isEncrypted
            if (encrypted) document.isAllSecurityToBeRemoved = true
            // A file with only an owner password is still encrypted; its fallback pages are drawn from a copy decrypted with no password.
            NativePageRasterizer(context, inputUri, if (encrypted) "" else null).use { rasterizer ->
                val fallbacks = GrayscaleConverter(document, rasterizer).convert(onProgress)
                saveAndFlush(context, document, outputUri)
                fallbacks
            }
        }
    }

/** Encoded size of [image] plus its soft mask, the bytes it adds to the file. */
private fun encodedSize(image: PDImageXObject): Long =
    image.cosObject.length + ((image.cosObject.getDictionaryObject(COSName.SMASK) as? COSStream)?.length ?: 0L)

/**
 * Re-encodes the images of [document] as JPEG at [quality], scaled by [downscale]. Text and vectors stay as they are; so do 1-bit images
 * and stencil masks (JPEG would blur them and drop a stencil's fill colour) and any image the JPEG would not make smaller.
 */
internal fun compressImages(document: PDDocument, quality: Float, downscale: Float, onProgress: (Int, Int) -> Unit = { _, _ -> }) {
    // Keyed by the image stream itself, so an image shared by several pages or forms gets the same result everywhere.
    val processed = IdentityHashMap<COSStream, PDImageXObject>()

    fun processResources(resources: PDResources?) {
        if (resources == null) return
        for (name in resources.xObjectNames) {
            try {
                when (val xobject = resources.getXObject(name)) {
                    is PDImageXObject -> {
                        val done = processed[xobject.cosObject]
                        if (done != null) {
                            resources.put(name, done)
                            continue
                        }
                        if (xobject.isStencil || xobject.bitsPerComponent == 1) {
                            processed[xobject.cosObject] = xobject
                            continue
                        }
                        var bitmap = xobject.image ?: continue
                        if (downscale < 1.0f) {
                            val w = (bitmap.width * downscale).toInt().coerceAtLeast(1)
                            val h = (bitmap.height * downscale).toInt().coerceAtLeast(1)
                            val scaled = bitmap.scale(w, h)
                            bitmap.recycle()
                            bitmap = scaled
                        }
                        val newImage = JPEGFactory.createFromImage(document, bitmap, quality)
                        bitmap.recycle()
                        val kept = if (encodedSize(newImage) < encodedSize(xobject)) newImage else xobject
                        resources.put(name, kept)
                        processed[xobject.cosObject] = kept
                    }
                    is PDFormXObject -> processResources(xobject.resources)
                    else -> {}
                }
            } catch (e: Exception) {
                Log.w(TAG, "Leaving image $name as it is", e)
            }
        }
    }

    val total = document.numberOfPages
    document.pages.forEachIndexed { i, page ->
        onProgress(i + 1, total)
        processResources(page.resources)
    }
}

/**
 * Writes [inputUri], a file that opens without a password (Compress works on the decrypted copy of one that needs it), to [outputUri] with
 * its images re-encoded for [level] ([compressImages]) and an owner password's restrictions removed. The source is parsed through temp
 * files ([withPdf]). Throws on failure.
 */
suspend fun compressPdf(context: Context, inputUri: Uri, outputUri: Uri, level: String, onProgress: (Int, Int) -> Unit) =
    withContext(Dispatchers.IO) {
        withPdf(context, inputUri, null) { document ->
            if (document.isEncrypted) document.isAllSecurityToBeRemoved = true
            val quality = when (level) { "Extreme" -> 0.4f; "Recommended" -> 0.7f; else -> 0.9f }
            val downscale = when (level) { "Extreme" -> 0.6f; "Recommended" -> 0.8f; else -> 1.0f }
            compressImages(document, quality, downscale, onProgress)
            saveAndFlush(context, document, outputUri)
        }
    }

/** Fit pages show the image at the size it would print at this resolution. */
private const val IMAGE_PAGE_DPI = 300f

/** Quality of JPEGs Image to PDF has to re-encode. */
private const val IMAGE_JPEG_QUALITY = 0.9f

/**
 * Writes one page per image in [imageUris], sized at 300 DPI (Fit) or centred on A4, and returns the page count; throws if no image could be
 * read, and skips the others that cannot. Baseline colour JPEGs are embedded byte for byte without location data, a turn becoming the page's
 * /Rotate; other JPEGs are re-encoded and other formats stored losslessly ([embedImage]).
 */
suspend fun convertImagesToPdf(context: Context, imageUris: List<Uri>, outputUri: Uri, pageSize: String, onProgress: (Int, Int) -> Unit): Int =
    withContext(Dispatchers.IO) {
        PDDocument(MemoryUsageSetting.setupTempFileOnly().setTempDir(context.cacheDir)).use { document ->
            imageUris.forEachIndexed { index, uri ->
                onProgress(index + 1, imageUris.size)
                val placed = embedImage(context, document, uri)
                if (placed == null) {
                    Log.w(TAG, "Skipping an image that cannot be read: $uri")
                    return@forEachIndexed
                }
                addImagePage(document, placed, pageSize == "A4")
            }
            val pages = document.numberOfPages
            if (pages == 0) throw IOException("None of the images could be read")
            saveAndFlush(context, document, outputUri)
            pages
        }
    }

/** An embedded image and the clockwise turn, in degrees, its page needs to show it upright. */
private class PlacedImage(val image: PDImageXObject, val rotation: Int)

/**
 * Embeds the image at [uri] in [document], or null if it cannot be read, including when it is too large for memory. Upright or turned
 * baseline 3-component JPEGs are streamed in as they are (pdfbox labels every JPEG DeviceRGB, and a mirror has no /Rotate); anything else is
 * decoded upright, JPEGs re-encoded and other formats stored losslessly.
 */
private fun embedImage(context: Context, document: PDDocument, uri: Uri): PlacedImage? {
    val resolver = context.contentResolver
    return try {
        val header = resolver.openInputStream(uri)?.buffered()?.use { input ->
            val header = JpegHeader.read(input)
            if (header != null && header.baseline && header.components == 3 && header.width > 0 && header.height > 0) {
                val rotation = when (header.orientation) {
                    ExifInterface.ORIENTATION_NORMAL -> 0
                    ExifInterface.ORIENTATION_ROTATE_180 -> 180
                    ExifInterface.ORIENTATION_ROTATE_90 -> 90
                    ExifInterface.ORIENTATION_ROTATE_270 -> 270
                    else -> null
                }
                if (rotation != null) return PlacedImage(embedJpeg(document, header, input), rotation)
            }
            header
        }
        val bitmap = ImageCodec.decodeUpright(ImageSource.of(resolver, uri)) ?: return null
        try {
            val image = if (header != null) JPEGFactory.createFromImage(document, bitmap, IMAGE_JPEG_QUALITY) else LosslessFactory.createFromImage(document, bitmap)
            PlacedImage(image, 0)
        } finally {
            bitmap.recycle()
        }
    } catch (e: Exception) {
        Log.w(TAG, "Cannot embed $uri", e)
        null
    } catch (e: OutOfMemoryError) {
        Log.w(TAG, "Cannot embed $uri", e)
        null
    }
}

/** An image XObject holding the JPEG whose [header] was read from [rest], copied into the document's temp storage without GPS data. */
private fun embedJpeg(document: PDDocument, header: JpegHeader, rest: InputStream): PDImageXObject {
    val stream = document.document.createCOSStream()
    stream.createRawOutputStream().use { header.copyWithoutGps(rest, it) }
    stream.setItem(COSName.TYPE, COSName.XOBJECT)
    stream.setItem(COSName.SUBTYPE, COSName.IMAGE)
    stream.setItem(COSName.FILTER, COSName.DCT_DECODE)
    stream.setItem(COSName.COLORSPACE, COSName.DEVICERGB)
    stream.setInt(COSName.BITS_PER_COMPONENT, 8)
    stream.setInt(COSName.WIDTH, header.width)
    stream.setInt(COSName.HEIGHT, header.height)
    return PDImageXObject(PDStream(stream), null)
}

private fun addImagePage(document: PDDocument, placed: PlacedImage, a4: Boolean) {
    val image = placed.image
    val turned = placed.rotation == 90 || placed.rotation == 270
    // The page is laid out in the image's stored orientation; /Rotate then turns page and image upright together.
    val rect = when {
        !a4 -> PDRectangle(image.width * 72f / IMAGE_PAGE_DPI, image.height * 72f / IMAGE_PAGE_DPI)
        turned -> PDRectangle(PDRectangle.A4.height, PDRectangle.A4.width)
        else -> PDRectangle.A4
    }
    val page = PDPage(rect)
    page.rotation = placed.rotation
    document.addPage(page)
    val scale = minOf(rect.width / image.width, rect.height / image.height)
    val width = image.width * scale
    val height = image.height * scale
    PDPageContentStream(document, page).use { it.drawImage(image, (rect.width - width) / 2, (rect.height - height) / 2, width, height) }
}

suspend fun convertPdfToImages(
    context: Context,
    pdfUri: Uri,
    outputUri: Uri,
    password: String?,
    selectedPages: List<Int>,
    format: String,
    quality: String,
    onProgress: (Int, Int) -> Unit
) = withContext(Dispatchers.IO) {
    // Protected files are decrypted to a cache copy, which the native renderer can open; the copy is deleted whatever happens.
    val decrypted = if (password != null) (decryptToCache(context, pdfUri, password) as? PasswordCheck.Opened)?.value?.uri else null
    try {
        val workingUri = decrypted ?: pdfUri
        context.contentResolver.requireOutputStream(outputUri).use { outputStream ->
            ZipOutputStream(outputStream).use { zipOut ->
                val pfd = context.contentResolver.openFileDescriptor(workingUri, "r") ?: throw IOException("Cannot read $workingUri")
                // PdfRenderer closes the descriptor itself, but not when its constructor throws.
                val opened = try {
                    PdfRenderer(pfd)
                } catch (e: Exception) {
                    pfd.close()
                    throw e
                }
                opened.use { renderer ->
                    val scale = when (quality) { "Ultra HD" -> 3.0f; "HD" -> 2.0f; "Standard" -> 1.5f; else -> 1.0f }
                    @Suppress("DEPRECATION") // WEBP_LOSSLESS needs API 30; older devices keep the old WEBP.
                    val cf = when (format) {
                        "PNG" -> Bitmap.CompressFormat.PNG
                        "WebP" -> if (Build.VERSION.SDK_INT >= 30) Bitmap.CompressFormat.WEBP_LOSSLESS else Bitmap.CompressFormat.WEBP
                        else -> Bitmap.CompressFormat.JPEG
                    }
                    val ext = format.lowercase()

                    selectedPages.forEachIndexed { index, pageIdx ->
                        if (pageIdx < renderer.pageCount) {
                            onProgress(index + 1, selectedPages.size)
                            renderer.openPage(pageIdx).use { page ->
                                val width = (page.width * scale).toInt().coerceAtLeast(1)
                                val height = (page.height * scale).toInt().coerceAtLeast(1)
                                val bitmap = createBitmap(width, height)
                                Canvas(bitmap).drawColor(android.graphics.Color.WHITE)
                                // Both modes, so content marked for screen only or for print only is in the image.
                                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_PRINT)

                                zipOut.putNextEntry(ZipEntry("page_${pageIdx + 1}.$ext"))
                                bitmap.compress(cf, if (format == "PNG") 100 else 90, zipOut)
                                zipOut.closeEntry()
                                bitmap.recycle()
                            }
                        }
                    }
                }
                zipOut.finish()
            }
        }
    } finally {
        deleteDecryptedCopy(context, decrypted)
    }
}

/**
 * Writes [document] to [outputUri]; [applyDefaults] fills a blank author with the default author, and the Metadata tool turns it off so a
 * cleared author stays cleared. The app writes no Creator or Producer of its own. Throws if the output cannot be opened or written, and
 * closes [document] either way (closing again is harmless, so `use {}` is fine).
 */
fun saveAndFlush(context: Context, document: PDDocument, outputUri: Uri, applyDefaults: Boolean = true) {
    try {
        if (applyDefaults) {
            val autoAuthor = PreferencesManager.getDefaultAuthor(context)
            if (autoAuthor.isNotEmpty() && document.documentInformation.author.isNullOrBlank()) document.documentInformation.author = autoAuthor
        }

        // "wt" truncates a reused file and falls back to "w"; "rwt" left 0-byte files on some devices (commit 0461d05).
        context.contentResolver.requireOutputStream(outputUri).use { os ->
            document.save(os)
            os.flush()
            if (os is FileOutputStream) {
                try {
                    os.fd.sync()
                } catch (e: IOException) {
                    Log.w(TAG, "Could not sync $outputUri", e)
                }
            }
        }
    } finally {
        document.close()
    }

    // Lets a MediaStore URI report its new size; document providers reject the update, which is expected.
    try {
        context.contentResolver.update(outputUri, ContentValues().apply { put(MediaStore.MediaColumns.IS_PENDING, 0) }, null, null)
    } catch (e: Exception) {
        Log.d(TAG, "No MediaStore update for $outputUri", e)
    }
}

/** Writes [inputUri], opened with [password], to [outputUri] as PDFBox parsed it, without encryption ([withPdf]). Throws on failure. */
suspend fun repairPdf(context: Context, inputUri: Uri, outputUri: Uri, password: String?) = withContext(Dispatchers.IO) {
    withPdf(context, inputUri, password) { document ->
        document.isAllSecurityToBeRemoved = true
        saveAndFlush(context, document, outputUri)
    }
}

/**
 * Saves [document] without its encryption as a new `decrypted_*.pdf` in [dir] and returns it. A partly written file is deleted before the
 * failure is rethrown.
 */
internal fun saveDecryptedCopy(document: PDDocument, dir: File): File {
    document.isAllSecurityToBeRemoved = true
    val file = File.createTempFile("decrypted_", ".pdf", dir)
    try {
        FileOutputStream(file).use { document.save(it) }
        return file
    } catch (e: Throwable) {
        file.delete()
        throw e
    }
}

/** Saves an unencrypted copy of [uri], opened with [password] through temp files ([withPdf]), in the cache folder. Blocking; throws on failure. */
internal fun decryptedCopy(context: Context, uri: Uri, password: String): File =
    withPdf(context, uri, password) { saveDecryptedCopy(it, context.cacheDir) }

/** A decrypted cache copy ([decryptToCache]) and its page count. */
class DecryptedCopy(val uri: Uri, val pageCount: Int)

/**
 * Writes an unencrypted copy of [uri], opened with [password], to the cache folder and counts its pages, told apart as [checkPassword]
 * does; a file without pages is unreadable. The native renderer cannot open protected files, so tools decrypt once and work on the copy;
 * delete it with [deleteDecryptedCopy]. No failure leaves a copy behind, and neither does a stopped check ([FileCheck]).
 */
suspend fun decryptToCache(context: Context, uri: Uri, password: String): PasswordCheck<DecryptedCopy> {
    var copy: File? = null
    return try {
        checkPassword(context, uri, password) { document ->
            val pages = document.numberOfPages
            if (pages == 0) return@checkPassword null
            val file = saveDecryptedCopy(document, context.cacheDir).also { copy = it }
            DecryptedCopy(Uri.fromFile(file), pages)
        }.also { if (it !is PasswordCheck.Opened) copy?.delete() }
    } catch (e: CancellationException) {
        // Cancelled while decrypting, checkPassword drops the copy it made, so no caller could delete it.
        copy?.delete()
        throw e
    }
}
