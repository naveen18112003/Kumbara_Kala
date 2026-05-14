package com.kumbara.kala.domain.model

/**
 * Represents the result of an AI benefit generation request.
 */
data class BenefitResult(
    val benefitTextEnglish: String,
    val benefitTextKannada: String,
    val isFromFallback: Boolean = false,
    val confidence: Float = 1.0f
)
