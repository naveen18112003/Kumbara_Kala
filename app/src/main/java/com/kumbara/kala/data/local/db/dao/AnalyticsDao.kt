package com.kumbara.kala.data.local.db.dao

import androidx.room.*
import com.kumbara.kala.data.local.db.entity.AnalyticsEventEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO for local analytics tracking.
 * Provides aggregation queries for dashboard stats.
 */
@Dao
interface AnalyticsDao {

    @Insert
    suspend fun insertEvent(event: AnalyticsEventEntity)

    @Query("SELECT * FROM analytics_events ORDER BY timestamp DESC")
    fun getAllEvents(): Flow<List<AnalyticsEventEntity>>

    @Query("SELECT COUNT(*) FROM analytics_events WHERE eventType = :type")
    fun getEventCount(type: String): Flow<Int>

    @Query("SELECT COUNT(*) FROM analytics_events WHERE eventType = 'card_generated'")
    fun getCardsGeneratedCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM analytics_events WHERE eventType = 'card_shared'")
    fun getCardsSharedCount(): Flow<Int>

    @Query(
        """SELECT productId, COUNT(*) as count 
        FROM analytics_events 
        WHERE eventType = 'card_generated' AND productId IS NOT NULL
        GROUP BY productId 
        ORDER BY count DESC 
        LIMIT :limit"""
    )
    suspend fun getTopProducts(limit: Int = 5): List<ProductEventCount>

    @Query("DELETE FROM analytics_events")
    suspend fun deleteAll()

    @Query(
        """SELECT COUNT(*) FROM analytics_events 
        WHERE timestamp >= :startTime AND timestamp <= :endTime"""
    )
    suspend fun getEventCountInRange(startTime: Long, endTime: Long): Int
}

data class ProductEventCount(
    val productId: Long?,
    val count: Int
)
