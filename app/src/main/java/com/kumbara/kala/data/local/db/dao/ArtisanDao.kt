package com.kumbara.kala.data.local.db.dao

import androidx.room.*
import com.kumbara.kala.data.local.db.entity.ArtisanEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO for artisan profile operations.
 * Only one artisan profile exists at a time.
 */
@Dao
interface ArtisanDao {

    @Query("SELECT * FROM artisans LIMIT 1")
    fun getArtisan(): Flow<ArtisanEntity?>

    @Query("SELECT * FROM artisans LIMIT 1")
    suspend fun getArtisanOnce(): ArtisanEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArtisan(artisan: ArtisanEntity): Long

    @Update
    suspend fun updateArtisan(artisan: ArtisanEntity)

    @Query("DELETE FROM artisans")
    suspend fun deleteAll()

    @Query("SELECT COUNT(*) FROM artisans")
    suspend fun getCount(): Int
}
