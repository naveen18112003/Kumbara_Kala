package com.kumbara.kala.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Handles sharing story cards via intents.
 * Supports WhatsApp direct sharing and generic share sheet.
 */
@Singleton
class ShareUtils @Inject constructor() {

    /**
     * Create a share intent for an image with optional caption.
     */
    fun createShareIntent(
        context: Context,
        imagePath: String,
        caption: String = "",
        targetPackage: String? = null
    ): Intent? {
        val file = File(imagePath)
        if (!file.exists()) return null

        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )

        return Intent(Intent.ACTION_SEND).apply {
            type = "image/*"
            putExtra(Intent.EXTRA_STREAM, uri)
            if (caption.isNotBlank()) {
                putExtra(Intent.EXTRA_TEXT, caption)
            }
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            targetPackage?.let { setPackage(it) }
        }
    }

    /**
     * Share directly to WhatsApp if available.
     */
    fun shareToWhatsApp(
        context: Context,
        imagePath: String,
        caption: String = ""
    ): Boolean {
        // Try WhatsApp first, then WhatsApp Business
        val packages = listOf(Constants.WHATSAPP_PACKAGE, Constants.WHATSAPP_BUSINESS_PACKAGE)

        for (pkg in packages) {
            if (isPackageInstalled(context, pkg)) {
                val intent = createShareIntent(context, imagePath, caption, pkg) ?: return false
                try {
                    context.startActivity(intent)
                    return true
                } catch (e: Exception) {
                    continue
                }
            }
        }

        // Fallback to generic share
        val intent = createShareIntent(context, imagePath, caption) ?: return false
        return try {
            context.startActivity(Intent.createChooser(intent, "Share Story Card"))
            true
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Check if WhatsApp is installed.
     */
    fun isWhatsAppInstalled(context: Context): Boolean {
        return isPackageInstalled(context, Constants.WHATSAPP_PACKAGE) ||
                isPackageInstalled(context, Constants.WHATSAPP_BUSINESS_PACKAGE)
    }

    private fun isPackageInstalled(context: Context, packageName: String): Boolean {
        return try {
            context.packageManager.getPackageInfo(packageName, 0)
            true
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Build a caption for the story card share.
     */
    fun buildShareCaption(
        artisanName: String,
        productName: String,
        benefitText: String,
        phoneNumber: String
    ): String {
        return buildString {
            appendLine("🏺 *$productName*")
            appendLine()
            appendLine(benefitText)
            appendLine()
            appendLine("🎨 Handcrafted by *$artisanName*")
            appendLine("📞 $phoneNumber")
            appendLine()
            appendLine("_Made with Kumbara-Kala_")
        }
    }
}
