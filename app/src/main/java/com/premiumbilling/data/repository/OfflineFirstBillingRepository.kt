package com.premiumbilling.data.repository

import com.premiumbilling.core.util.GstCalculator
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
import com.premiumbilling.domain.model.CreateInvoiceInput
import com.premiumbilling.domain.model.DashboardMetrics
import com.premiumbilling.domain.model.ReportMetrics
import com.premiumbilling.domain.repository.BillingRepository
import java.time.LocalDate
import java.time.ZoneId
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

class OfflineFirstBillingRepository @Inject constructor(
    private val businessDao: BusinessDao,
    private val customerDao: CustomerDao,
    private val productDao: ProductDao,
    private val invoiceDao: InvoiceDao,
    private val expenseDao: ExpenseDao
) : BillingRepository {

    override fun observeActiveBusiness(): Flow<BusinessEntity?> = businessDao.observeActiveBusiness()
    override fun observeBusinesses(): Flow<List<BusinessEntity>> = businessDao.observeBusinesses()
    override suspend fun saveBusiness(entity: BusinessEntity): Long = businessDao.upsert(entity)
    override suspend fun setActiveBusiness(id: Long) = businessDao.setActive(id)

    override fun observeCustomers(businessId: Long): Flow<List<CustomerEntity>> = customerDao.observeByBusiness(businessId)
    override suspend fun saveCustomer(entity: CustomerEntity): Long = customerDao.upsert(entity)
    override suspend fun deleteCustomer(id: Long) = customerDao.delete(id)

    override fun observeProducts(businessId: Long): Flow<List<ProductEntity>> = productDao.observeByBusiness(businessId)
    override fun observeLowStockProducts(businessId: Long): Flow<List<ProductEntity>> = productDao.observeLowStockByBusiness(businessId)
    override suspend fun saveProduct(entity: ProductEntity): Long = productDao.upsert(entity)
    override suspend fun deleteProduct(id: Long) = productDao.deleteById(id)

    override fun observeInvoices(businessId: Long): Flow<List<InvoiceEntity>> = invoiceDao.observeByBusiness(businessId)

    override suspend fun createInvoice(input: CreateInvoiceInput): Long {
        val lineTotals = input.lines.map { line ->
            val gross = line.quantity * line.unitPrice
            val discount = gross * line.discountPercent / 100.0
            val taxable = gross - discount
            val tax = GstCalculator.calculateTax(taxable, line.gstPercent, input.isInterState)
            val totalTax = tax.cgst + tax.sgst + tax.igst
            Triple(taxable, tax, totalTax)
        }

        val subTotal = lineTotals.sumOf { it.first }
        val cgst = lineTotals.sumOf { it.second.cgst }
        val sgst = lineTotals.sumOf { it.second.sgst }
        val igst = lineTotals.sumOf { it.second.igst }
        val grand = subTotal + cgst + sgst + igst
        val due = (grand - input.paidAmount).coerceAtLeast(0.0)

        val invoiceId = invoiceDao.insertInvoice(
            InvoiceEntity(
                businessId = input.businessId,
                customerId = input.customerId,
                invoiceNumber = input.invoiceNumber,
                invoiceType = input.invoiceType,
                paymentMode = input.paymentMode,
                subTotal = subTotal,
                discountAmount = input.lines.sumOf { it.quantity * it.unitPrice * (it.discountPercent / 100.0) },
                cgstAmount = cgst,
                sgstAmount = sgst,
                igstAmount = igst,
                grandTotal = grand,
                paidAmount = input.paidAmount,
                dueAmount = due,
                status = if (due == 0.0) "PAID" else "PARTIAL",
                createdAtEpochMs = System.currentTimeMillis()
            )
        )

        val items = input.lines.zip(lineTotals).map { (line, totals) ->
            InvoiceItemEntity(
                invoiceId = invoiceId,
                productId = line.productId,
                quantity = line.quantity,
                unitPrice = line.unitPrice,
                discountPercent = line.discountPercent,
                taxableAmount = totals.first,
                gstPercent = line.gstPercent,
                gstAmount = totals.third,
                totalAmount = totals.first + totals.third
            )
        }
        invoiceDao.insertInvoiceItems(items)

        input.lines.forEach { line ->
            productDao.updateStock(line.productId, -line.quantity)
        }
        if (due > 0) customerDao.updateOutstanding(input.customerId, due)

        return invoiceId
    }

    override fun observeExpenses(businessId: Long): Flow<List<ExpenseEntity>> = expenseDao.observeByBusiness(businessId)
    override suspend fun saveExpense(entity: ExpenseEntity): Long = expenseDao.upsert(entity)

    override fun observeDashboardMetrics(businessId: Long): Flow<DashboardMetrics> = combine(
        invoiceDao.observeTotalSales(businessId),
        expenseDao.observeTotalExpense(businessId),
        invoiceDao.observeTotalReceivable(businessId),
        productDao.observeLowStockByBusiness(businessId)
    ) { sales, expenses, receivables, lowStock ->
        DashboardMetrics(sales, expenses, receivables, lowStock.size)
    }

    override fun observeReportMetrics(businessId: Long): Flow<ReportMetrics> {
        val zone = ZoneId.systemDefault()
        val now = LocalDate.now(zone)
        val todayStart = now.atStartOfDay(zone).toInstant().toEpochMilli()
        val todayEnd = now.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli() - 1
        val monthStart = now.withDayOfMonth(1).atStartOfDay(zone).toInstant().toEpochMilli()
        val monthEnd = now.plusMonths(1).withDayOfMonth(1).atStartOfDay(zone).toInstant().toEpochMilli() - 1

        return combine(
            invoiceDao.observeSalesBetween(businessId, todayStart, todayEnd),
            invoiceDao.observeSalesBetween(businessId, monthStart, monthEnd),
            invoiceDao.observeTotalSales(businessId),
            expenseDao.observeTotalExpense(businessId),
            invoiceDao.observeInvoiceCount(businessId),
            invoiceDao.observeTotalReceivable(businessId)
        ) { todaySales, monthlySales, totalSales, totalExpenses, totalInvoices, receivables ->
            ReportMetrics(
                todaySales = todaySales,
                monthlySales = monthlySales,
                totalSales = totalSales,
                totalExpenses = totalExpenses,
                totalProfit = totalSales - totalExpenses,
                totalInvoices = totalInvoices,
                receivables = receivables
            )
        }
    }
}
