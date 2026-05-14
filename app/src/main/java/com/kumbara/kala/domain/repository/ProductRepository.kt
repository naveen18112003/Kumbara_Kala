package com.kumbara.kala.domain.repository

import com.kumbara.kala.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getAllProducts(): Flow<List<Product>>
    fun getProductById(id: Long): Flow<Product?>
    suspend fun getProductByIdOnce(id: Long): Product?
    fun getProductsByCategory(category: String): Flow<List<Product>>
    fun searchProducts(query: String): Flow<List<Product>>
    fun getFilteredProducts(category: String?, query: String?, sortBy: String): Flow<List<Product>>
    suspend fun addProduct(product: Product): Long
    suspend fun updateProduct(product: Product)
    suspend fun deleteProduct(id: Long)
    fun getProductCount(): Flow<Int>
    fun getCategories(): Flow<List<String>>
}
