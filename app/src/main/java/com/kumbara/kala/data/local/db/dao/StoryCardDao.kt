package com.kumbara.kala.data.local.db.dao

import androidx.room.*
import com.kumbara.kala.data.local.db.entity.StoryCardEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO for story card operations.
 * Supports querying by product and full list retrieval.
 */
@Dao
interface StoryCardDao {

    @Query("SELECT * FROM story_cards ORDER BY updatedAt DESC")
    fun getAllCards(): Flow<List<StoryCardEntity>>

    @Query("SELECT * FROM story_cards WHERE id = :id")
    fun getCardById(id: Long): Flow<StoryCardEntity?>

    @Query("SELECT * FROM story_cards WHERE id = :id")
    suspend fun getCardByIdOnce(id: Long): StoryCardEntity?

    @Query("SELECT * FROM story_cards WHERE productId = :productId ORDER BY updatedAt DESC")
    fun getCardsByProduct(productId: Long): Flow<List<StoryCardEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCard(card: StoryCardEntity): Long

    @Update
    suspend fun updateCard(card: StoryCardEntity)

    @Delete
    suspend fun deleteCard(card: StoryCardEntity)

    @Query("DELETE FROM story_cards WHERE id = :id")
    suspend fun deleteCardById(id: Long)

    @Query("SELECT COUNT(*) FROM story_cards")
    fun getCardCount(): Flow<Int>
}
