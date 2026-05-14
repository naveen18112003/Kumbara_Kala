package com.kumbara.kala.domain.repository

import com.kumbara.kala.domain.model.StoryCard
import kotlinx.coroutines.flow.Flow

interface StoryCardRepository {
    fun getAllCards(): Flow<List<StoryCard>>
    fun getCardById(id: Long): Flow<StoryCard?>
    suspend fun getCardByIdOnce(id: Long): StoryCard?
    fun getCardsByProduct(productId: Long): Flow<List<StoryCard>>
    suspend fun saveCard(card: StoryCard): Long
    suspend fun updateCard(card: StoryCard)
    suspend fun deleteCard(id: Long)
    fun getCardCount(): Flow<Int>
}
