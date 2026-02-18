package com.premiumbilling.domain.repository

import com.premiumbilling.data.local.entity.BusinessEntity
import com.premiumbilling.data.local.entity.CustomerEntity
import com.premiumbilling.data.local.entity.ExpenseEntity
import com.premiumbilling.data.local.entity.InvoiceEntity
import com.premiumbilling.data.local.entity.ProductEntity
import com.premiumbilling.domain.model.CreateInvoiceInput
import com.premiumbilling.domain.model.DashboardMetrics
import kotlinx.coroutines.flow.Flow

interface BillingRepository {
    fun observeActiveBusiness(): Flow<BusinessEntity?>
    fun observeBusinesses(): Flow<List<BusinessEntity>>
    suspend fun saveBusiness(entity: BusinessEntity): Long
    suspend fun setActiveBusiness(id: Long)

    fun observeCustomers(businessId: Long): Flow<List<CustomerEntity>>
    suspend fun saveCustomer(entity: CustomerEntity): Long

    fun observeProducts(businessId: Long): Flow<List<ProductEntity>>
    fun observeLowStockProducts(businessId: Long): Flow<List<ProductEntity>>
    suspend fun saveProduct(entity: ProductEntity): Long

    fun observeInvoices(businessId: Long): Flow<List<InvoiceEntity>>
    suspend fun createInvoice(input: CreateInvoiceInput): Long

    fun observeExpenses(businessId: Long): Flow<List<ExpenseEntity>>
    suspend fun saveExpense(entity: ExpenseEntity): Long

    fun observeDashboardMetrics(businessId: Long): Flow<DashboardMetrics>
}
