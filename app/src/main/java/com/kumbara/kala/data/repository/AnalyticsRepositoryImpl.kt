package com.kumbara.kala.data.repository

import com.kumbara.kala.data.local.db.dao.AnalyticsDao
import com.kumbara.kala.data.local.db.entity.AnalyticsEventEntity
import com.kumbara.kala.domain.model.AnalyticsEvent
import com.kumbara.kala.domain.model.EventType
import com.kumbara.kala.domain.repository.AnalyticsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AnalyticsRepositoryImpl @Inject constructor(
    private val analyticsDao: AnalyticsDao
) : AnalyticsRepository {

    override suspend fun trackEvent(event: AnalyticsEvent) {
        analyticsDao.insertEvent(event.toEntity())
    }

    override fun getAllEvents(): Flow<List<AnalyticsEvent>> {
        return analyticsDao.getAllEvents().map { list -> list.map { it.toDomain() } }
    }

    override fun getEventCount(type: EventType): Flow<Int> {
        return analyticsDao.getEventCount(type.value)
    }

    override fun getCardsGeneratedCount(): Flow<Int> {
        return analyticsDao.getCardsGeneratedCount()
    }

    override fun getCardsSharedCount(): Flow<Int> {
        return analyticsDao.getCardsSharedCount()
    }

    override suspend fun clearAll() {
        analyticsDao.deleteAll()
    }

    private fun AnalyticsEventEntity.toDomain() = AnalyticsEvent(
        id = id,
        eventType = EventType.fromString(eventType),
        eventData = eventData,
        productId = productId,
        timestamp = timestamp
    )

    private fun AnalyticsEvent.toEntity() = AnalyticsEventEntity(
        id = id,
        eventType = eventType.value,
        eventData = eventData,
        productId = productId,
        timestamp = timestamp
    )
}
