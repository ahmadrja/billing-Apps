package com.premiumbilling.presentation.invoices

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.premiumbilling.domain.model.CreateInvoiceInput
import com.premiumbilling.domain.model.InvoiceLineInput
import com.premiumbilling.domain.repository.BillingRepository
import com.premiumbilling.domain.usecase.CreateInvoiceUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class InvoiceViewModel @Inject constructor(
    repository: BillingRepository,
    private val createInvoiceUseCase: CreateInvoiceUseCase
) : ViewModel() {

    private val activeBusiness = repository.observeActiveBusiness()
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    val products = activeBusiness.flatMapLatest { business ->
        business?.let { repository.observeProducts(it.id) } ?: flowOf(emptyList())
    }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val customers = activeBusiness.flatMapLatest { business ->
        business?.let { repository.observeCustomers(it.id) } ?: flowOf(emptyList())
    }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val invoices = activeBusiness.flatMapLatest { business ->
        business?.let { repository.observeInvoices(it.id) } ?: flowOf(emptyList())
    }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun createSimpleInvoice(
        customerId: Long,
        productId: Long,
        quantity: Double,
        paidAmount: Double,
        isInterState: Boolean
    ) {
        val businessId = activeBusiness.value?.id ?: return
        val product = products.value.firstOrNull { it.id == productId } ?: return
        if (quantity <= 0.0) return

        val input = CreateInvoiceInput(
            businessId = businessId,
            customerId = customerId,
            invoiceNumber = "INV-${System.currentTimeMillis().toString().takeLast(6)}",
            invoiceType = "GST",
            paymentMode = "UPI",
            paidAmount = paidAmount,
            isInterState = isInterState,
            lines = listOf(
                InvoiceLineInput(
                    productId = productId,
                    quantity = quantity,
                    unitPrice = product.sellingPrice,
                    discountPercent = 0.0,
                    gstPercent = product.gstPercent
                )
            )
        )

        viewModelScope.launch {
            createInvoiceUseCase(input)
        }
    }
}
