package com.kumbara.kala.data.repository

import com.kumbara.kala.data.local.db.dao.StoryCardDao
import com.kumbara.kala.data.local.db.entity.StoryCardEntity
import com.kumbara.kala.domain.model.StoryCard
import com.kumbara.kala.domain.repository.StoryCardRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StoryCardRepositoryImpl @Inject constructor(
    private val storyCardDao: StoryCardDao
) : StoryCardRepository {

    override fun getAllCards(): Flow<List<StoryCard>> {
        return storyCardDao.getAllCards().map { list -> list.map { it.toDomain() } }
    }

    override fun getCardById(id: Long): Flow<StoryCard?> {
        return storyCardDao.getCardById(id).map { it?.toDomain() }
    }

    override suspend fun getCardByIdOnce(id: Long): StoryCard? {
        return storyCardDao.getCardByIdOnce(id)?.toDomain()
    }

    override fun getCardsByProduct(productId: Long): Flow<List<StoryCard>> {
        return storyCardDao.getCardsByProduct(productId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun saveCard(card: StoryCard): Long {
        return storyCardDao.insertCard(card.toEntity())
    }

    override suspend fun updateCard(card: StoryCard) {
        storyCardDao.updateCard(card.toEntity().copy(updatedAt = System.currentTimeMillis()))
    }

    override suspend fun deleteCard(id: Long) {
        storyCardDao.deleteCardById(id)
    }

    override fun getCardCount(): Flow<Int> {
        return storyCardDao.getCardCount()
    }

    private fun StoryCardEntity.toDomain() = StoryCard(
        id = id,
        productId = productId,
        benefitText = benefitText,
        benefitTextKannada = benefitTextKannada,
        artisanName = artisanName,
        artisanPhone = artisanPhone,
        templateId = templateId,
        cardImagePath = cardImagePath,
        exportedImagePath = exportedImagePath,
        isEdited = isEdited,
        fontScale = fontScale,
        textPositionY = textPositionY,
        createdAt = createdAt,
        updatedAt = updatedAt
    )

    private fun StoryCard.toEntity() = StoryCardEntity(
        id = id,
        productId = productId,
        benefitText = benefitText,
        benefitTextKannada = benefitTextKannada,
        artisanName = artisanName,
        artisanPhone = artisanPhone,
        templateId = templateId,
        cardImagePath = cardImagePath,
        exportedImagePath = exportedImagePath,
        isEdited = isEdited,
        fontScale = fontScale,
        textPositionY = textPositionY,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
