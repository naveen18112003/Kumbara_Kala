package com.kumbara.kala.data.local.file

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Environment
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Manages file storage operations using scoped storage.
 * Handles image saving, loading, caching, and cleanup.
 */
@Singleton
class FileStorageManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val productImagesDir: File
        get() = File(context.filesDir, "product_images").also { it.mkdirs() }

    private val cardImagesDir: File
        get() = File(context.filesDir, "card_images").also { it.mkdirs() }

    private val exportDir: File
        get() = File(context.filesDir, "exports").also { it.mkdirs() }

    private val cacheDir: File
        get() = File(context.cacheDir, "image_cache").also { it.mkdirs() }

    private val thumbnailDir: File
        get() = File(context.cacheDir, "thumbnails").also { it.mkdirs() }

    /**
     * Save a product image from URI, returns the saved file path.
     */
    suspend fun saveProductImage(uri: Uri): String = withContext(Dispatchers.IO) {
        val fileName = "product_${generateTimestamp()}.jpg"
        val file = File(productImagesDir, fileName)

        try {
            context.contentResolver.openInputStream(uri)?.use { input ->
                FileOutputStream(file).use { output ->
                    input.copyTo(output)
                }
            } ?: throw IOException("Failed to open input stream for URI: $uri")
        } catch (e: Exception) {
            file.delete()
            throw e
        }

        file.absolutePath
    }

    /**
     * Save a bitmap as a product image, returns the saved file path.
     */
    suspend fun saveProductBitmap(bitmap: Bitmap, quality: Int = 90): String = withContext(Dispatchers.IO) {
        val fileName = "product_${generateTimestamp()}.jpg"
        val file = File(productImagesDir, fileName)

        try {
            FileOutputStream(file).use { output ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, quality, output)
            }
        } catch (e: Exception) {
            file.delete()
            throw e
        }

        file.absolutePath
    }

    /**
     * Save a story card bitmap, returns the saved file path.
     */
    suspend fun saveCardImage(bitmap: Bitmap, quality: Int = 95): String = withContext(Dispatchers.IO) {
        val fileName = "card_${generateTimestamp()}.png"
        val file = File(cardImagesDir, fileName)

        try {
            FileOutputStream(file).use { output ->
                bitmap.compress(Bitmap.CompressFormat.PNG, quality, output)
            }
        } catch (e: Exception) {
            file.delete()
            throw e
        }

        file.absolutePath
    }

    /**
     * Export a card for sharing, returns the export file path.
     */
    suspend fun exportCard(bitmap: Bitmap, quality: Int = 95): String = withContext(Dispatchers.IO) {
        val fileName = "KumbaraKala_${generateTimestamp()}.png"
        val file = File(exportDir, fileName)

        try {
            FileOutputStream(file).use { output ->
                bitmap.compress(Bitmap.CompressFormat.PNG, quality, output)
            }
        } catch (e: Exception) {
            file.delete()
            throw e
        }

        file.absolutePath
    }

    /**
     * Generate a thumbnail for a product image.
     */
    suspend fun generateThumbnail(imagePath: String, maxSize: Int = 256): String = withContext(Dispatchers.IO) {
        val fileName = "thumb_${File(imagePath).nameWithoutExtension}.jpg"
        val file = File(thumbnailDir, fileName)

        if (file.exists()) return@withContext file.absolutePath

        val options = BitmapFactory.Options().apply {
            inJustDecodeBounds = true
        }
        BitmapFactory.decodeFile(imagePath, options)

        val sampleSize = calculateSampleSize(options.outWidth, options.outHeight, maxSize, maxSize)
        options.apply {
            inJustDecodeBounds = false
            inSampleSize = sampleSize
        }

        val bitmap = BitmapFactory.decodeFile(imagePath, options)
            ?: throw IOException("Failed to decode image: $imagePath")

        try {
            FileOutputStream(file).use { output ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, output)
            }
        } finally {
            bitmap.recycle()
        }

        file.absolutePath
    }

    /**
     * Load a bitmap from file path with optional size constraints.
     */
    suspend fun loadBitmap(path: String, maxWidth: Int = 0, maxHeight: Int = 0): Bitmap? =
        withContext(Dispatchers.IO) {
            try {
                if (maxWidth > 0 && maxHeight > 0) {
                    val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
                    BitmapFactory.decodeFile(path, options)
                    options.apply {
                        inSampleSize = calculateSampleSize(outWidth, outHeight, maxWidth, maxHeight)
                        inJustDecodeBounds = false
                    }
                    BitmapFactory.decodeFile(path, options)
                } else {
                    BitmapFactory.decodeFile(path)
                }
            } catch (e: Exception) {
                null
            }
        }

    /**
     * Delete a file by path.
     */
    suspend fun deleteFile(path: String): Boolean = withContext(Dispatchers.IO) {
        try {
            File(path).delete()
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Get the File object for a given path (for FileProvider).
     */
    fun getFile(path: String): File = File(path)

    /**
     * Clear all cached images.
     */
    suspend fun clearCache(): Long = withContext(Dispatchers.IO) {
        var freedBytes = 0L
        cacheDir.listFiles()?.forEach { file ->
            freedBytes += file.length()
            file.delete()
        }
        thumbnailDir.listFiles()?.forEach { file ->
            freedBytes += file.length()
            file.delete()
        }
        freedBytes
    }

    /**
     * Get total storage used by the app.
     */
    suspend fun getStorageUsed(): Long = withContext(Dispatchers.IO) {
        var totalSize = 0L
        listOf(productImagesDir, cardImagesDir, exportDir, cacheDir, thumbnailDir).forEach { dir ->
            dir.walkTopDown().forEach { file ->
                if (file.isFile) totalSize += file.length()
            }
        }
        totalSize
    }

    private fun generateTimestamp(): String {
        return SimpleDateFormat("yyyyMMdd_HHmmss_SSS", Locale.US).format(Date())
    }

    private fun calculateSampleSize(
        rawWidth: Int, rawHeight: Int,
        reqWidth: Int, reqHeight: Int
    ): Int {
        var sampleSize = 1
        if (rawHeight > reqHeight || rawWidth > reqWidth) {
            val halfHeight = rawHeight / 2
            val halfWidth = rawWidth / 2
            while (halfHeight / sampleSize >= reqHeight && halfWidth / sampleSize >= reqWidth) {
                sampleSize *= 2
            }
        }
        return sampleSize
    }
}
