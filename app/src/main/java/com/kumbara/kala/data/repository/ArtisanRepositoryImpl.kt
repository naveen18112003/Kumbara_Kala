package com.kumbara.kala.data.repository

import com.kumbara.kala.data.local.db.dao.ArtisanDao
import com.kumbara.kala.data.local.db.entity.ArtisanEntity
import com.kumbara.kala.domain.model.Artisan
import com.kumbara.kala.domain.repository.ArtisanRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ArtisanRepositoryImpl @Inject constructor(
    private val artisanDao: ArtisanDao
) : ArtisanRepository {

    override fun getArtisan(): Flow<Artisan?> {
        return artisanDao.getArtisan().map { it?.toDomain() }
    }

    override suspend fun getArtisanOnce(): Artisan? {
        return artisanDao.getArtisanOnce()?.toDomain()
    }

    override suspend fun saveArtisan(artisan: Artisan): Long {
        return artisanDao.insertArtisan(artisan.toEntity())
    }

    override suspend fun updateArtisan(artisan: Artisan) {
        artisanDao.updateArtisan(artisan.toEntity().copy(updatedAt = System.currentTimeMillis()))
    }

    override suspend fun hasProfile(): Boolean {
        return artisanDao.getCount() > 0
    }

    private fun ArtisanEntity.toDomain() = Artisan(
        id = id,
        name = name,
        village = village,
        yearsOfExperience = yearsOfExperience,
        phoneNumber = phoneNumber,
        heritageStory = heritageStory,
        profileImagePath = profileImagePath,
        createdAt = createdAt,
        updatedAt = updatedAt
    )

    private fun Artisan.toEntity() = ArtisanEntity(
        id = id,
        name = name,
        village = village,
        yearsOfExperience = yearsOfExperience,
        phoneNumber = phoneNumber,
        heritageStory = heritageStory,
        profileImagePath = profileImagePath,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
