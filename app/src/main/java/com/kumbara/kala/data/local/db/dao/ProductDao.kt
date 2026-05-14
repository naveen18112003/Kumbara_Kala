package com.kumbara.kala.data.local.db.dao

import androidx.room.*
import com.kumbara.kala.data.local.db.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO for product CRUD operations.
 * Supports search, filter by category, and sorting.
 */
@Dao
interface ProductDao {

    @Query("SELECT * FROM products ORDER BY updatedAt DESC")
    fun getAllProducts(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE id = :id")
    fun getProductById(id: Long): Flow<ProductEntity?>

    @Query("SELECT * FROM products WHERE id = :id")
    suspend fun getProductByIdOnce(id: Long): ProductEntity?

    @Query("SELECT * FROM products WHERE category = :category ORDER BY updatedAt DESC")
    fun getProductsByCategory(category: String): Flow<List<ProductEntity>>

    @Query(
        """SELECT * FROM products 
        WHERE name LIKE '%' || :query || '%' 
        OR description LIKE '%' || :query || '%' 
        ORDER BY updatedAt DESC"""
    )
    fun searchProducts(query: String): Flow<List<ProductEntity>>

    @Query(
        """SELECT * FROM products 
        WHERE (:category IS NULL OR category = :category) 
        AND (:query IS NULL OR name LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%') 
        ORDER BY 
            CASE WHEN :sortBy = 'name' THEN name END ASC,
            CASE WHEN :sortBy = 'date' THEN updatedAt END DESC,
            CASE WHEN :sortBy = 'category' THEN category END ASC,
            updatedAt DESC"""
    )
    fun getFilteredProducts(
        category: String? = null,
        query: String? = null,
        sortBy: String = "date"
    ): Flow<List<ProductEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: ProductEntity): Long

    @Update
    suspend fun updateProduct(product: ProductEntity)

    @Delete
    suspend fun deleteProduct(product: ProductEntity)

    @Query("DELETE FROM products WHERE id = :id")
    suspend fun deleteProductById(id: Long)

    @Query("SELECT COUNT(*) FROM products")
    fun getProductCount(): Flow<Int>

    @Query("SELECT DISTINCT category FROM products ORDER BY category")
    fun getCategories(): Flow<List<String>>
}
