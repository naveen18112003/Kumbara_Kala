package com.kumbara.kala.domain.model

/**
 * Domain model for a generated story card.
 */
data class StoryCard(
    val id: Long = 0,
    val productId: Long,
    val benefitText: String,
    val benefitTextKannada: String = "",
    val artisanName: String,
    val artisanPhone: String,
    val templateId: String = "default",
    val cardImagePath: String? = null,
    val exportedImagePath: String? = null,
    val isEdited: Boolean = false,
    val fontScale: Float = 1.0f,
    val textPositionY: Float = 0.7f,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
