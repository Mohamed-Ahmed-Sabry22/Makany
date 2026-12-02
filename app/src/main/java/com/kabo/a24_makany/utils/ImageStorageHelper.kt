package com.kabo.a24_makany.utils

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext
import java.io.File
import java.io.IOException
import java.util.UUID

class ImageStorageHelper(
    private val context: Context
) {

    suspend fun saveImage(uri: Uri): String {
        var imageFile: File? = null

        return try {
            withContext(Dispatchers.IO) {
                val imagesDir = File(context.filesDir, "makany")
                if (!imagesDir.exists() && !imagesDir.mkdirs()) {
                    throw IOException("Could not create image directory")
                }

                val file = File(imagesDir, "${UUID.randomUUID()}.jpg")
                imageFile = file

                val inputStream = context.contentResolver.openInputStream(uri)
                    ?: throw IOException("Could not open selected image")

                inputStream.use { input ->
                    file.outputStream().use { output ->
                        input.copyTo(output)
                    }
                }

                file.absolutePath
            }
        } catch (e: CancellationException) {
            imageFile?.let { cleanupPartialImage(it.absolutePath) }
            throw e
        } catch (e: Exception) {
            imageFile?.let { cleanupPartialImage(it.absolutePath) }
            throw e
        }
    }

    suspend fun deleteImage(path: String): Boolean = withContext(Dispatchers.IO) {
        deleteManagedImage(path)
    }

    private suspend fun cleanupPartialImage(path: String) {
        withContext(NonCancellable + Dispatchers.IO) {
            deleteManagedImage(path)
        }
    }

    private fun deleteManagedImage(path: String): Boolean {
        return try {
            val imagesDir = File(context.filesDir, "makany").canonicalFile
            val directoryPrefix = imagesDir.path.trimEnd(File.separatorChar) + File.separator
            val target = File(path).canonicalFile

            if (!target.path.startsWith(directoryPrefix) || !target.isFile) {
                false
            } else {
                target.delete()
            }
        } catch (_: IOException) {
            false
        } catch (_: SecurityException) {
            false
        }
    }

    fun createCameraImageUri(): Uri {
        val imagesDir = File(context.cacheDir, "camera")

        if (!imagesDir.exists()) {
            imagesDir.mkdirs()
        }

        val imageFile = File(
            imagesDir,
            "camera_${System.currentTimeMillis()}.jpg"
        )

        return FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider",
            imageFile
        )
    }
}