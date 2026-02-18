package com.premiumbilling.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.premiumbilling.data.local.dao.BusinessDao
import com.premiumbilling.data.local.dao.CustomerDao
import com.premiumbilling.data.local.dao.ExpenseDao
import com.premiumbilling.data.local.dao.InvoiceDao
import com.premiumbilling.data.local.dao.ProductDao
import com.premiumbilling.data.local.entity.BusinessEntity
import com.premiumbilling.data.local.entity.CustomerEntity
import com.premiumbilling.data.local.entity.ExpenseEntity
import com.premiumbilling.data.local.entity.InvoiceEntity
import com.premiumbilling.data.local.entity.InvoiceItemEntity
import com.premiumbilling.data.local.entity.ProductEntity

@Database(
    entities = [BusinessEntity::class, CustomerEntity::class, ProductEntity::class, InvoiceEntity::class, InvoiceItemEntity::class, ExpenseEntity::class],
    version = 1,
    exportSchema = true
)
abstract class BillingDatabase : RoomDatabase() {
    abstract fun businessDao(): BusinessDao
    abstract fun customerDao(): CustomerDao
    abstract fun productDao(): ProductDao
    abstract fun invoiceDao(): InvoiceDao
    abstract fun expenseDao(): ExpenseDao
}
