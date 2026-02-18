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
        return repository.createInvoice(input)
    }
}
