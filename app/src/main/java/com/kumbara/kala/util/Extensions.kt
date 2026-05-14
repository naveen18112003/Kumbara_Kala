package com.kumbara.kala.util

import android.content.Context
import android.widget.Toast
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Extension functions used throughout the app.
 */

fun Context.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, message, duration).show()
}

fun Long.toFormattedDate(pattern: String = "dd MMM yyyy"): String {
    return try {
        SimpleDateFormat(pattern, Locale.getDefault()).format(Date(this))
    } catch (e: Exception) {
        ""
    }
}

fun Long.toFormattedDateTime(): String {
    return toFormattedDate("dd MMM yyyy, hh:mm a")
}

fun Long.toReadableFileSize(): String {
    if (this <= 0) return "0 B"
    val units = arrayOf("B", "KB", "MB", "GB")
    val group = (Math.log10(this.toDouble()) / Math.log10(1024.0)).toInt()
    return "%.1f %s".format(this / Math.pow(1024.0, group.toDouble()), units[group])
}

fun String.capitalizeWords(): String {
    return split(" ").joinToString(" ") { word ->
        word.lowercase().replaceFirstChar { it.uppercase() }
    }
}

fun String.truncate(maxLength: Int, ellipsis: String = "..."): String {
    return if (length > maxLength) take(maxLength - ellipsis.length) + ellipsis else this
}
