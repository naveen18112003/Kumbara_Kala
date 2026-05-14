package com.kumbara.kala.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.kumbara.kala.data.local.db.converter.Converters
import com.kumbara.kala.data.local.db.dao.AnalyticsDao
import com.kumbara.kala.data.local.db.dao.ArtisanDao
import com.kumbara.kala.data.local.db.dao.ProductDao
import com.kumbara.kala.data.local.db.dao.StoryCardDao
import com.kumbara.kala.data.local.db.entity.AnalyticsEventEntity
import com.kumbara.kala.data.local.db.entity.ArtisanEntity
import com.kumbara.kala.data.local.db.entity.ProductEntity
import com.kumbara.kala.data.local.db.entity.StoryCardEntity

/**
 * Main Room database for Kumbara-Kala.
 * Contains all entities and provides DAO access.
 */
@Database(
    entities = [
        ArtisanEntity::class,
        ProductEntity::class,
        StoryCardEntity::class,
        AnalyticsEventEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class KumbaraDatabase : RoomDatabase() {
    abstract fun artisanDao(): ArtisanDao
    abstract fun productDao(): ProductDao
    abstract fun storyCardDao(): StoryCardDao
    abstract fun analyticsDao(): AnalyticsDao

    companion object {
        const val DATABASE_NAME = "kumbara_kala_db"
    }
}
