package com.kumbara.kala.domain.model

/**
 * Product categories for clay items.
 */
enum class ProductCategory(val displayNameEn: String, val displayNameKn: String) {
    POTS("Pots", "ಮಡಕೆಗಳು"),
    LAMPS("Lamps", "ದೀಪಗಳು"),
    UTENSILS("Utensils", "ಪಾತ್ರೆಗಳು"),
    DECOR("Decor", "ಅಲಂಕಾರ"),
    OTHERS("Others", "ಇತರೆ");

    companion object {
        fun fromString(value: String): ProductCategory {
            return entries.find {
                it.name.equals(value, ignoreCase = true) ||
                it.displayNameEn.equals(value, ignoreCase = true) ||
                it.displayNameKn == value
            } ?: OTHERS
        }
    }
}
