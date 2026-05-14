package com.kumbara.kala.util

object Constants {
    // Card dimensions
    const val CARD_WIDTH = 1080
    const val CARD_HEIGHT = 1080
    const val CARD_PADDING = 60

    // Image constraints
    const val MAX_IMAGE_WIDTH = 2048
    const val MAX_IMAGE_HEIGHT = 2048
    const val THUMBNAIL_SIZE = 256
    const val COMPRESSION_QUALITY = 85

    // API
    const val GEMINI_BASE_URL = "https://generativelanguage.googleapis.com/"
    const val API_TIMEOUT_SECONDS = 30L

    // Database
    const val DB_NAME = "kumbara_kala_db"

    // File Provider
    const val FILE_PROVIDER_AUTHORITY = "com.kumbara.kala.fileprovider"

    // Touch targets
    const val MIN_TOUCH_TARGET_DP = 48

    // Templates
    val CARD_TEMPLATES = listOf("default", "elegant", "rustic", "modern", "heritage")

    // Share
    const val WHATSAPP_PACKAGE = "com.whatsapp"
    const val WHATSAPP_BUSINESS_PACKAGE = "com.whatsapp.w4b"
}
