package com.kumbara.kala.domain.model

import org.junit.Assert.*
import org.junit.Test

class ProductCategoryTest {

    @Test
    fun `fromString matches by name`() {
        assertEquals(ProductCategory.POTS, ProductCategory.fromString("POTS"))
        assertEquals(ProductCategory.LAMPS, ProductCategory.fromString("LAMPS"))
    }

    @Test
    fun `fromString matches case insensitive`() {
        assertEquals(ProductCategory.POTS, ProductCategory.fromString("pots"))
        assertEquals(ProductCategory.DECOR, ProductCategory.fromString("Decor"))
    }

    @Test
    fun `fromString matches by display name`() {
        assertEquals(ProductCategory.POTS, ProductCategory.fromString("Pots"))
        assertEquals(ProductCategory.UTENSILS, ProductCategory.fromString("Utensils"))
    }

    @Test
    fun `fromString matches by Kannada name`() {
        assertEquals(ProductCategory.POTS, ProductCategory.fromString("ಮಡಕೆಗಳು"))
        assertEquals(ProductCategory.LAMPS, ProductCategory.fromString("ದೀಪಗಳು"))
    }

    @Test
    fun `fromString returns OTHERS for unknown`() {
        assertEquals(ProductCategory.OTHERS, ProductCategory.fromString("xyz"))
        assertEquals(ProductCategory.OTHERS, ProductCategory.fromString(""))
    }

    @Test
    fun `all categories have display names`() {
        ProductCategory.entries.forEach {
            assertTrue(it.displayNameEn.isNotBlank())
            assertTrue(it.displayNameKn.isNotBlank())
        }
    }
}
