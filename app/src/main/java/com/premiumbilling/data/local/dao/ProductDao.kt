package com.premiumbilling.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.premiumbilling.data.local.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Query("SELECT * FROM products WHERE businessId = :businessId ORDER BY name")
    fun observeByBusiness(businessId: Long): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE businessId = :businessId AND stockQty <= lowStockThreshold ORDER BY stockQty ASC")
    fun observeLowStockByBusiness(businessId: Long): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE id = :productId LIMIT 1")
    suspend fun getById(productId: Long): ProductEntity?

    @Query("UPDATE products SET stockQty = stockQty + :delta WHERE id = :productId")
    suspend fun updateStock(productId: Long, delta: Double)

    @Query("DELETE FROM products WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: ProductEntity): Long
}
