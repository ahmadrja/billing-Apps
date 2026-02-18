package com.premiumbilling.domain.model

data class DashboardMetrics(
    val totalSales: Double,
    val totalExpenses: Double,
    val receivables: Double,
    val lowStockCount: Int
)

data class ReportMetrics(
    val todaySales: Double,
    val monthlySales: Double,
    val totalSales: Double,
    val totalExpenses: Double,
    val totalProfit: Double,
    val totalInvoices: Int,
    val receivables: Double
)

data class InvoiceLineInput(
    val productId: Long,
    val quantity: Double,
    val unitPrice: Double,
    val discountPercent: Double,
    val gstPercent: Double
)

data class CreateInvoiceInput(
    val businessId: Long,
    val customerId: Long,
    val invoiceNumber: String,
    val invoiceType: String,
    val paymentMode: String,
    val paidAmount: Double,
    val isInterState: Boolean,
    val lines: List<InvoiceLineInput>
)

data class AiInsight(
    val title: String,
    val description: String,
    val severity: String
)
