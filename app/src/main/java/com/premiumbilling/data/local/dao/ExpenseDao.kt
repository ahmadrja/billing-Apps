package com.premiumbilling.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.premiumbilling.data.local.entity.ExpenseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expenses WHERE businessId = :businessId ORDER BY createdAtEpochMs DESC")
    fun observeByBusiness(businessId: Long): Flow<List<ExpenseEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: ExpenseEntity): Long

    @Query("SELECT COALESCE(SUM(amount), 0.0) FROM expenses WHERE businessId = :businessId")
    fun observeTotalExpense(businessId: Long): Flow<Double>
}
