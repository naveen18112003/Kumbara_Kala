package com.kumbara.kala.data.local.db.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Room entity representing a generated story card.
 * Has a foreign key to the product it was generated for.
 */
@Entity(
    tableName = "story_cards",
    foreignKeys = [
        ForeignKey(
            entity = ProductEntity::class,
            parentColumns = ["id"],
            childColumns = ["productId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["productId"])]
)
data class StoryCardEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val productId: Long,
    val benefitText: String,
    val benefitTextKannada: String = "",
    val artisanName: String,
    val artisanPhone: String,
    val templateId: String = "default",
    val cardImagePath: String? = null,
    val exportedImagePath: String? = null,
    val isEdited: Boolean = false,
    val fontScale: Float = 1.0f,
    val textPositionY: Float = 0.7f,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
