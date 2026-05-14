package com.kumbara.kala.util

import com.kumbara.kala.domain.model.BenefitResult
import org.junit.Assert.*
import org.junit.Test

class FallbackBenefitsTest {

    private val fallbackBenefits = FallbackBenefits()

    @Test
    fun `getRandomBenefit returns result for POTS`() {
        val result = fallbackBenefits.getRandomBenefit("POTS", "en")
        assertNotNull(result)
        assertTrue(result.benefitTextEnglish.isNotBlank())
        assertTrue(result.benefitTextKannada.isNotBlank())
        assertTrue(result.isFromFallback)
    }

    @Test
    fun `getRandomBenefit returns result for LAMPS`() {
        val result = fallbackBenefits.getRandomBenefit("LAMPS", "en")
        assertNotNull(result)
        assertTrue(result.benefitTextEnglish.isNotBlank())
    }

    @Test
    fun `getRandomBenefit returns result for unknown category`() {
        val result = fallbackBenefits.getRandomBenefit("UNKNOWN", "en")
        assertNotNull(result)
        // Should fallback to OTHERS
        assertTrue(result.benefitTextEnglish.isNotBlank())
    }

    @Test
    fun `getAllBenefits returns multiple for each category`() {
        val pots = fallbackBenefits.getAllBenefits("POTS")
        assertTrue(pots.size >= 2)

        val lamps = fallbackBenefits.getAllBenefits("LAMPS")
        assertTrue(lamps.size >= 2)
    }

    @Test
    fun `benefits have Kannada translations`() {
        val benefits = fallbackBenefits.getAllBenefits("UTENSILS")
        benefits.forEach {
            assertTrue(it.benefitTextKannada.isNotBlank())
        }
    }
}
