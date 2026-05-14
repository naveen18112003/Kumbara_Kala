package com.kumbara.kala.domain.repository

import com.kumbara.kala.domain.model.BenefitResult

interface AiBenefitRepository {
    suspend fun generateBenefit(
        productName: String,
        category: String,
        description: String,
        language: String
    ): BenefitResult

    fun getFallbackBenefit(category: String, language: String): BenefitResult
}
