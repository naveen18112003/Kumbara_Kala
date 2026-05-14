package com.kumbara.kala.domain.model

/**
 * Domain model for local analytics events.
 */
data class AnalyticsEvent(
    val id: Long = 0,
    val eventType: EventType,
    val eventData: String = "",
    val productId: Long? = null,
    val timestamp: Long = System.currentTimeMillis()
)

enum class EventType(val value: String) {
    CARD_GENERATED("card_generated"),
    CARD_SHARED("card_shared"),
    CARD_EXPORTED("card_exported"),
    PRODUCT_ADDED("product_added"),
    PRODUCT_VIEWED("product_viewed"),
    BENEFIT_GENERATED("benefit_generated"),
    APP_OPENED("app_opened");

    companion object {
        fun fromString(value: String): EventType {
            return entries.find { it.value == value } ?: APP_OPENED
        }
    }
}
