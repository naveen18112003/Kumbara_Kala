package com.kumbara.kala.domain.repository

import com.kumbara.kala.domain.model.AnalyticsEvent
import com.kumbara.kala.domain.model.EventType
import kotlinx.coroutines.flow.Flow

interface AnalyticsRepository {
    suspend fun trackEvent(event: AnalyticsEvent)
    fun getAllEvents(): Flow<List<AnalyticsEvent>>
    fun getEventCount(type: EventType): Flow<Int>
    fun getCardsGeneratedCount(): Flow<Int>
    fun getCardsSharedCount(): Flow<Int>
    suspend fun clearAll()
}
