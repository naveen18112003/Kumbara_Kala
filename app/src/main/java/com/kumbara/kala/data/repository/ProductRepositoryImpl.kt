package com.kumbara.kala.data.repository

import com.kumbara.kala.data.local.db.dao.ProductDao
import com.kumbara.kala.data.local.db.entity.ProductEntity
import com.kumbara.kala.domain.model.Product
import com.kumbara.kala.domain.model.ProductCategory
import com.kumbara.kala.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepositoryImpl @Inject constructor(
    private val productDao: ProductDao
) : ProductRepository {

    override fun getAllProducts(): Flow<List<Product>> {
        return productDao.getAllProducts().map { list -> list.map { it.toDomain() } }
    }

    override fun getProductById(id: Long): Flow<Product?> {
        return productDao.getProductById(id).map { it?.toDomain() }
    }

    override suspend fun getProductByIdOnce(id: Long): Product? {
        return productDao.getProductByIdOnce(id)?.toDomain()
    }

    override fun getProductsByCategory(category: String): Flow<List<Product>> {
        return productDao.getProductsByCategory(category).map { list -> list.map { it.toDomain() } }
    }

    override fun searchProducts(query: String): Flow<List<Product>> {
        return productDao.searchProducts(query).map { list -> list.map { it.toDomain() } }
    }

    override fun getFilteredProducts(
        category: String?,
        query: String?,
        sortBy: String
    ): Flow<List<Product>> {
        return productDao.getFilteredProducts(category, query, sortBy)
            .map { list -> list.map { it.toDomain() } }
    }

    override suspend fun addProduct(product: Product): Long {
        return productDao.insertProduct(product.toEntity())
    }

    override suspend fun updateProduct(product: Product) {
        productDao.updateProduct(product.toEntity().copy(updatedAt = System.currentTimeMillis()))
    }

    override suspend fun deleteProduct(id: Long) {
        productDao.deleteProductById(id)
    }

    override fun getProductCount(): Flow<Int> {
        return productDao.getProductCount()
    }

    override fun getCategories(): Flow<List<String>> {
        return productDao.getCategories()
    }

    private fun ProductEntity.toDomain() = Product(
        id = id,
        name = name,
        category = ProductCategory.fromString(category),
        description = description,
        imagePath = imagePath,
        thumbnailPath = thumbnailPath,
        createdAt = createdAt,
        updatedAt = updatedAt
    )

    private fun Product.toEntity() = ProductEntity(
        id = id,
        name = name,
        category = category.name,
        description = description,
        imagePath = imagePath,
        thumbnailPath = thumbnailPath,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
