package com.kumbara.kala.util

import com.kumbara.kala.domain.model.BenefitResult
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Provides fallback benefit text when AI is unavailable (offline, API failure, etc.)
 * Categorized by product type with English and Kannada versions.
 */
@Singleton
class FallbackBenefits @Inject constructor() {

    private val benefitsMap = mapOf(
        "POTS" to listOf(
            BenefitResult(
                benefitTextEnglish = "Clay pots naturally keep water cool without electricity, saving energy while providing refreshing, mineral-rich drinking water. The porous surface allows gentle evaporation that cools water by 10-15°F.",
                benefitTextKannada = "ಮಣ್ಣಿನ ಮಡಕೆಗಳು ವಿದ್ಯುತ್ ಇಲ್ಲದೆ ನೀರನ್ನು ತಂಪಾಗಿಡುತ್ತವೆ. ಸರಂಧ್ರ ಮೇಲ್ಮೈ ನೀರನ್ನು 10-15°F ತಂಪಾಗಿಸುತ್ತದೆ.",
                isFromFallback = true
            ),
            BenefitResult(
                benefitTextEnglish = "Traditional clay pots add essential minerals like calcium, iron, and magnesium to stored water. The alkaline nature of clay helps balance the pH level of water naturally.",
                benefitTextKannada = "ಸಾಂಪ್ರದಾಯಿಕ ಮಣ್ಣಿನ ಮಡಕೆಗಳು ನೀರಿಗೆ ಕ್ಯಾಲ್ಸಿಯಂ, ಕಬ್ಬಿಣ ಮತ್ತು ಮೆಗ್ನೀಷಿಯಂನಂತಹ ಅಗತ್ಯ ಖನಿಜಗಳನ್ನು ಸೇರಿಸುತ್ತವೆ.",
                isFromFallback = true
            ),
            BenefitResult(
                benefitTextEnglish = "Cooking in clay pots enhances the flavor of food naturally. The slow, even heat distribution preserves nutrients and creates rich, authentic tastes passed down through generations.",
                benefitTextKannada = "ಮಣ್ಣಿನ ಮಡಕೆಗಳಲ್ಲಿ ಅಡುಗೆ ಮಾಡುವುದರಿಂದ ಆಹಾರದ ರುಚಿ ಹೆಚ್ಚಾಗುತ್ತದೆ. ನಿಧಾನ, ಸಮ ಶಾಖ ಪೋಷಕಾಂಶಗಳನ್ನು ಉಳಿಸುತ್ತದೆ.",
                isFromFallback = true
            )
        ),
        "LAMPS" to listOf(
            BenefitResult(
                benefitTextEnglish = "Handcrafted clay lamps create a warm, soothing ambiance that LED lights cannot replicate. The gentle flicker of a diya promotes calmness and traditional spiritual connection.",
                benefitTextKannada = "ಕೈಯಿಂದ ತಯಾರಿಸಿದ ಮಣ್ಣಿನ ದೀಪಗಳು ಬೆಚ್ಚನೆಯ, ಸುಖಕರ ವಾತಾವರಣವನ್ನು ಸೃಷ್ಟಿಸುತ್ತವೆ. ಹಣತೆಯ ಮೃದು ಬೆಳಕು ಶಾಂತಿ ಮತ್ತು ಆಧ್ಯಾತ್ಮಿಕ ಸಂಪರ್ಕವನ್ನು ಉತ್ತೇಜಿಸುತ್ತದೆ.",
                isFromFallback = true
            ),
            BenefitResult(
                benefitTextEnglish = "Clay diyas are 100% eco-friendly and biodegradable. Unlike plastic or metal alternatives, they return to earth naturally, supporting sustainable festivals and celebrations.",
                benefitTextKannada = "ಮಣ್ಣಿನ ಹಣತೆಗಳು ಸಂಪೂರ್ಣ ಪರಿಸರ ಸ್ನೇಹಿ ಮತ್ತು ಜೈವಿಕ ವಿಘಟನೆಯಾಗಬಲ್ಲವು. ಇವು ಸುಸ್ಥಿರ ಹಬ್ಬ ಮತ್ತು ಆಚರಣೆಗಳನ್ನು ಬೆಂಬಲಿಸುತ್ತವೆ.",
                isFromFallback = true
            )
        ),
        "UTENSILS" to listOf(
            BenefitResult(
                benefitTextEnglish = "Clay utensils are free from harmful chemicals found in non-stick coatings. Food cooked in clay vessels retains nutrients better and gains a unique, earthy flavor.",
                benefitTextKannada = "ಮಣ್ಣಿನ ಪಾತ್ರೆಗಳಲ್ಲಿ ಹಾನಿಕಾರಕ ರಾಸಾಯನಿಕಗಳಿಲ್ಲ. ಮಣ್ಣಿನ ಪಾತ್ರೆಗಳಲ್ಲಿ ಬೇಯಿಸಿದ ಆಹಾರ ಪೋಷಕಾಂಶಗಳನ್ನು ಉಳಿಸಿಕೊಳ್ಳುತ್ತದೆ.",
                isFromFallback = true
            ),
            BenefitResult(
                benefitTextEnglish = "Traditional clay curd pots maintain the perfect temperature for fermentation, producing thick, creamy yogurt. The porous walls absorb excess moisture for ideal consistency.",
                benefitTextKannada = "ಸಾಂಪ್ರದಾಯಿಕ ಮಣ್ಣಿನ ಮೊಸರು ಮಡಕೆಗಳು ಹುದುಗುವಿಕೆಗೆ ಸೂಕ್ತ ತಾಪಮಾನವನ್ನು ಕಾಯ್ದುಕೊಳ್ಳುತ್ತವೆ, ದಪ್ಪ ಮೊಸರನ್ನು ಉತ್ಪಾದಿಸುತ್ತವೆ.",
                isFromFallback = true
            )
        ),
        "DECOR" to listOf(
            BenefitResult(
                benefitTextEnglish = "Each handcrafted clay decor piece is unique, carrying the artisan's personal touch and centuries of cultural heritage. No two pieces are ever identical.",
                benefitTextKannada = "ಪ್ರತಿ ಕೈಯಿಂದ ತಯಾರಿಸಿದ ಮಣ್ಣಿನ ಅಲಂಕಾರ ವಸ್ತು ವಿಶಿಷ್ಟವಾಗಿದೆ, ಕುಶಲಕರ್ಮಿಯ ವೈಯಕ್ತಿಕ ಸ್ಪರ್ಶ ಮತ್ತು ಶತಮಾನಗಳ ಸಾಂಸ್ಕೃತಿಕ ಪರಂಪರೆಯನ್ನು ಹೊಂದಿದೆ.",
                isFromFallback = true
            ),
            BenefitResult(
                benefitTextEnglish = "Clay home decor naturally regulates humidity in living spaces. Terracotta pieces absorb excess moisture and release it slowly, creating a healthier indoor environment.",
                benefitTextKannada = "ಮಣ್ಣಿನ ಗೃಹ ಅಲಂಕಾರ ವಸ್ತುಗಳು ಮನೆಯಲ್ಲಿ ತೇವಾಂಶವನ್ನು ನೈಸರ್ಗಿಕವಾಗಿ ನಿಯಂತ್ರಿಸುತ್ತವೆ, ಆರೋಗ್ಯಕರ ಒಳಾಂಗಣ ಪರಿಸರವನ್ನು ಸೃಷ್ಟಿಸುತ್ತವೆ.",
                isFromFallback = true
            )
        ),
        "OTHERS" to listOf(
            BenefitResult(
                benefitTextEnglish = "Handmade clay products support sustainable living and local artisan communities. Each purchase helps preserve traditional pottery skills passed through generations.",
                benefitTextKannada = "ಕೈಯಿಂದ ತಯಾರಿಸಿದ ಮಣ್ಣಿನ ಉತ್ಪನ್ನಗಳು ಸುಸ್ಥಿರ ಜೀವನ ಮತ್ತು ಸ್ಥಳೀಯ ಕುಶಲಕರ್ಮಿ ಸಮುದಾಯಗಳನ್ನು ಬೆಂಬಲಿಸುತ್ತವೆ.",
                isFromFallback = true
            ),
            BenefitResult(
                benefitTextEnglish = "Clay products are 100% natural and biodegradable. Made from earth, they return to earth—leaving zero environmental footprint for future generations.",
                benefitTextKannada = "ಮಣ್ಣಿನ ಉತ್ಪನ್ನಗಳು ಸಂಪೂರ್ಣ ನೈಸರ್ಗಿಕ ಮತ್ತು ಜೈವಿಕ ವಿಘಟನೆಯಾಗಬಲ್ಲವು. ಭೂಮಿಯಿಂದ ಮಾಡಲ್ಪಟ್ಟ ಇವು ಭೂಮಿಗೆ ಮರಳುತ್ತವೆ.",
                isFromFallback = true
            )
        )
    )

    fun getRandomBenefit(category: String, language: String): BenefitResult {
        val categoryKey = category.uppercase()
        val benefits = benefitsMap[categoryKey] ?: benefitsMap["OTHERS"]!!
        return benefits.random()
    }

    fun getAllBenefits(category: String): List<BenefitResult> {
        val categoryKey = category.uppercase()
        return benefitsMap[categoryKey] ?: benefitsMap["OTHERS"]!!
    }
}
