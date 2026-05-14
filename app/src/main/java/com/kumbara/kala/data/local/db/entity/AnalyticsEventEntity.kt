package com.kumbara.kala.data.local.db.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Room entity for tracking local analytics events.
 * Events include card generation, sharing, favoriting.
 */
@Entity(
    tableName = "analytics_events",
    indices = [Index(value = ["eventType"])]
)
data class AnalyticsEventEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val eventType: String,
    val eventData: String = "",
    val productId: Long? = null,
    val timestamp: Long = System.currentTimeMillis()
)
