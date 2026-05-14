package com.kumbara.kala.domain.model

/**
 * Domain model for artisan profile.
 */
data class Artisan(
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
