package com.premiumbilling.core.di

import android.content.Context
import androidx.room.Room
import com.premiumbilling.data.local.BillingDatabase
import com.premiumbilling.data.local.dao.BusinessDao
import com.premiumbilling.data.local.dao.CustomerDao
import com.premiumbilling.data.local.dao.ExpenseDao
import com.premiumbilling.data.local.dao.InvoiceDao
import com.premiumbilling.data.local.dao.ProductDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): BillingDatabase =
        Room.databaseBuilder(context, BillingDatabase::class.java, "premium_billing.db").build()

    @Provides fun provideBusinessDao(db: BillingDatabase): BusinessDao = db.businessDao()
    @Provides fun provideCustomerDao(db: BillingDatabase): CustomerDao = db.customerDao()
    @Provides fun provideProductDao(db: BillingDatabase): ProductDao = db.productDao()
    @Provides fun provideInvoiceDao(db: BillingDatabase): InvoiceDao = db.invoiceDao()
    @Provides fun provideExpenseDao(db: BillingDatabase): ExpenseDao = db.expenseDao()
}
