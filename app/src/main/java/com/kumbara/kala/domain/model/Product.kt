package com.kumbara.kala.domain.model

/**
 * Domain model for a clay product.
 */
data class Product(
    val id: Long = 0,
    val name: String,
    val category: ProductCategory,
    val description: String = "",
    val imagePath: String,
    val thumbnailPath: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
