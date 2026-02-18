package com.premiumbilling.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.premiumbilling.data.local.entity.CustomerEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomerDao {
    @Query("SELECT * FROM customers WHERE businessId = :businessId ORDER BY name")
    fun observeByBusiness(businessId: Long): Flow<List<CustomerEntity>>

    @Query("SELECT * FROM customers WHERE id = :customerId LIMIT 1")
    suspend fun getById(customerId: Long): CustomerEntity?

    @Query("UPDATE customers SET outstandingBalance = outstandingBalance + :delta WHERE id = :customerId")
    suspend fun updateOutstanding(customerId: Long, delta: Double)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: CustomerEntity): Long

    @Query("DELETE FROM customers WHERE id = :id")
    suspend fun delete(id: Long)
}
