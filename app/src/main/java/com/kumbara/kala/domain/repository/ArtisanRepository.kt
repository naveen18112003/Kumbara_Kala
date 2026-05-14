package com.kumbara.kala.domain.repository

import com.kumbara.kala.domain.model.Artisan
import kotlinx.coroutines.flow.Flow

interface ArtisanRepository {
    fun getArtisan(): Flow<Artisan?>
    suspend fun getArtisanOnce(): Artisan?
    suspend fun saveArtisan(artisan: Artisan): Long
    suspend fun updateArtisan(artisan: Artisan)
    suspend fun hasProfile(): Boolean
}
