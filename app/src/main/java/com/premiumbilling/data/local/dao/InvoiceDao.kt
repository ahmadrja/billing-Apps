package com.premiumbilling.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.premiumbilling.data.local.entity.InvoiceEntity
import com.premiumbilling.data.local.entity.InvoiceItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface InvoiceDao {
    @Query("SELECT * FROM invoices WHERE businessId = :businessId ORDER BY createdAtEpochMs DESC")
    fun observeByBusiness(businessId: Long): Flow<List<InvoiceEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInvoice(entity: InvoiceEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInvoiceItems(items: List<InvoiceItemEntity>)

    @Query("SELECT COALESCE(SUM(grandTotal), 0.0) FROM invoices WHERE businessId = :businessId")
    fun observeTotalSales(businessId: Long): Flow<Double>

    @Query("SELECT COALESCE(SUM(dueAmount), 0.0) FROM invoices WHERE businessId = :businessId")
    fun observeTotalReceivable(businessId: Long): Flow<Double>

    @Query("SELECT COALESCE(SUM(grandTotal), 0.0) FROM invoices WHERE businessId = :businessId AND createdAtEpochMs BETWEEN :startEpochMs AND :endEpochMs")
    fun observeSalesBetween(businessId: Long, startEpochMs: Long, endEpochMs: Long): Flow<Double>

    @Query("SELECT COUNT(*) FROM invoices WHERE businessId = :businessId")
    fun observeInvoiceCount(businessId: Long): Flow<Int>
}
