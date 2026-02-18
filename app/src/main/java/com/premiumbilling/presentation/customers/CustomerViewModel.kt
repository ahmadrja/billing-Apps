package com.premiumbilling.presentation.customers

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.premiumbilling.data.local.entity.CustomerEntity
import com.premiumbilling.domain.repository.BillingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class CustomerViewModel @Inject constructor(
    private val repository: BillingRepository
) : ViewModel() {

    private val activeBusiness = repository.observeActiveBusiness()
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    val customers: StateFlow<List<CustomerEntity>> = activeBusiness
        .flatMapLatest { business ->
            business?.let { repository.observeCustomers(it.id) } ?: flowOf(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun addCustomer(name: String, phone: String, gstin: String?, creditLimit: Double) {
        val businessId = activeBusiness.value?.id ?: return
        if (name.isBlank()) return
        viewModelScope.launch {
            repository.saveCustomer(
                CustomerEntity(
                    businessId = businessId,
                    name = name.trim(),
                    phone = phone.trim(),
                    email = "",
                    gstin = gstin?.takeIf { it.isNotBlank() },
                    creditLimit = creditLimit,
                    outstandingBalance = 0.0
                )
            )
        }
    }

    fun deleteCustomer(id: Long) {
        viewModelScope.launch { repository.deleteCustomer(id) }
    }
}
