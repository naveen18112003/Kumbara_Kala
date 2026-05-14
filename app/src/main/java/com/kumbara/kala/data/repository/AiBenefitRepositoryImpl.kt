package com.kumbara.kala.data.repository

import com.kumbara.kala.BuildConfig
import com.kumbara.kala.data.local.datastore.PreferencesManager
import com.kumbara.kala.data.remote.api.GeminiApiService
import com.kumbara.kala.data.remote.dto.*
import com.kumbara.kala.domain.model.BenefitResult
import com.kumbara.kala.domain.repository.AiBenefitRepository
import com.kumbara.kala.util.FallbackBenefits
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.withTimeout
import javax.inject.Inject
import javax.inject.Singleton

/**
 * AI Benefit generation using Google Gemini 2.5 Flash.
 * Falls back to local templates when offline or on API failure.
 */
@Singleton
class AiBenefitRepositoryImpl @Inject constructor(
    private val geminiApiService: GeminiApiService,
    private val preferencesManager: PreferencesManager,
    private val fallbackBenefits: FallbackBenefits
) : AiBenefitRepository {

    companion object {
        private const val TIMEOUT_MS = 30_000L
        private const val MAX_RETRIES = 2
    }

    override suspend fun generateBenefit(
        productName: String,
        category: String,
        description: String,
        language: String
    ): BenefitResult {
        // Get API key from DataStore or BuildConfig
        val apiKey = preferencesManager.geminiApiKey.firstOrNull()?.takeIf { it.isNotBlank() }
            ?: BuildConfig.GEMINI_API_KEY

        if (apiKey.isBlank() || apiKey == "YOUR_GEMINI_API_KEY_HERE") {
            return getFallbackBenefit(category, language)
        }

        var lastException: Exception? = null

        repeat(MAX_RETRIES + 1) { attempt ->
            try {
                val result = withTimeout(TIMEOUT_MS) {
                    val prompt = buildPrompt(productName, category, description, language)
                    val request = GeminiRequest(
                        contents = listOf(
                            GeminiContent(
                                parts = listOf(GeminiPart(text = prompt))
                            )
                        ),
                        generationConfig = GenerationConfig(
                            temperature = 0.7f,
                            maxOutputTokens = 512,
                            topP = 0.9f,
                            topK = 40
                        ),
                        safetySettings = listOf(
                            SafetySetting("HARM_CATEGORY_HARASSMENT", "BLOCK_MEDIUM_AND_ABOVE"),
                            SafetySetting("HARM_CATEGORY_HATE_SPEECH", "BLOCK_MEDIUM_AND_ABOVE"),
                            SafetySetting("HARM_CATEGORY_SEXUALLY_EXPLICIT", "BLOCK_MEDIUM_AND_ABOVE"),
                            SafetySetting("HARM_CATEGORY_DANGEROUS_CONTENT", "BLOCK_MEDIUM_AND_ABOVE")
                        )
                    )

                    geminiApiService.generateContent(apiKey, request)
                }

                val text = result.extractText()
                if (!text.isNullOrBlank()) {
                    val sanitized = sanitizeResponse(text)
                    if (sanitized.isNotBlank()) {
                        return parseBenefitResponse(sanitized, language)
                    }
                }

                // If we get here, response was empty or invalid
                if (attempt == MAX_RETRIES) {
                    return getFallbackBenefit(category, language)
                }
            } catch (e: Exception) {
                lastException = e
                if (attempt == MAX_RETRIES) {
                    return getFallbackBenefit(category, language)
                }
            }
        }

        return getFallbackBenefit(category, language)
    }

    override fun getFallbackBenefit(category: String, language: String): BenefitResult {
        return fallbackBenefits.getRandomBenefit(category, language)
    }

    private fun buildPrompt(
        productName: String,
        category: String,
        description: String,
        language: String
    ): String {
        return """
            You are a marketing expert helping traditional Indian clay artisans create benefit descriptions for their products.
            
            Product: $productName
            Category: $category
            Description: ${description.ifBlank { "A traditional handmade clay $category item" }}
            
            Generate a concise, science-backed benefit description for this clay product. 
            The benefit should be:
            1. Factual and based on known properties of clay/terracotta
            2. Concise (2-3 sentences max, suitable for a WhatsApp marketing card)
            3. Culturally sensitive and respectful of Indian pottery traditions
            4. Avoid any medical claims or health misinformation
            5. Written in a warm, inviting tone
            
            Respond in the following format exactly:
            ENGLISH: [benefit text in English]
            KANNADA: [benefit text in Kannada/ಕನ್ನಡ]
            
            Only provide the benefit text, no additional commentary.
        """.trimIndent()
    }

    private fun parseBenefitResponse(response: String, language: String): BenefitResult {
        val englishMatch = Regex("ENGLISH:\\s*(.+?)(?=KANNADA:|$)", RegexOption.DOT_MATCHES_ALL)
            .find(response)?.groupValues?.get(1)?.trim()
        val kannadaMatch = Regex("KANNADA:\\s*(.+?)$", RegexOption.DOT_MATCHES_ALL)
            .find(response)?.groupValues?.get(1)?.trim()

        val englishText = englishMatch ?: response.trim()
        val kannadaText = kannadaMatch ?: ""

        return BenefitResult(
            benefitTextEnglish = englishText.take(300),
            benefitTextKannada = kannadaText.take(500),
            isFromFallback = false
        )
    }

    private fun sanitizeResponse(text: String): String {
        // Remove any potentially harmful content patterns
        var sanitized = text.trim()

        // Remove markdown formatting
        sanitized = sanitized.replace(Regex("[*_~`]"), "")

        // Remove any URLs
        sanitized = sanitized.replace(Regex("https?://\\S+"), "")

        // Remove excessive newlines
        sanitized = sanitized.replace(Regex("\n{3,}"), "\n\n")

        return sanitized
    }
}
