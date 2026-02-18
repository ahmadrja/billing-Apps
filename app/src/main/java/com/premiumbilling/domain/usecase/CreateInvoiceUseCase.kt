package com.premiumbilling.domain.usecase

import com.premiumbilling.domain.model.CreateInvoiceInput
import com.premiumbilling.domain.repository.BillingRepository
import javax.inject.Inject

class CreateInvoiceUseCase @Inject constructor(
    private val repository: BillingRepository
) {
    suspend operator fun invoke(input: CreateInvoiceInput): Long {
        require(input.lines.isNotEmpty()) { "Invoice must contain at least one line item" }
        require(input.paidAmount >= 0.0) { "Paid amount cannot be negative" }
        require(input.lines.all { it.quantity > 0 }) { "Line item quantity must be greater than zero" }
        require(input.lines.all { it.unitPrice >= 0 }) { "Unit price cannot be negative" }
        return repository.createInvoice(input)
    }
}
