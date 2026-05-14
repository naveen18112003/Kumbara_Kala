package com.kumbara.kala.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity representing an artisan's profile.
 * Stores personal and heritage information.
 */
@Entity(tableName = "artisans")
data class ArtisanEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val village: String,
    val yearsOfExperience: Int,
    val phoneNumber: String,
    val heritageStory: String = "",
    val profileImagePath: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
