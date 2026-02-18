package com.premiumbilling.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.premiumbilling.data.local.entity.BusinessEntity
import com.premiumbilling.domain.model.DashboardMetrics
import com.premiumbilling.domain.repository.BillingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: BillingRepository
) : ViewModel() {

    val activeBusiness: StateFlow<BusinessEntity?> = repository.observeActiveBusiness()
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    val metrics: StateFlow<DashboardMetrics?> = activeBusiness
        .flatMapLatest { business ->
            business?.let { repository.observeDashboardMetrics(it.id).map { metrics -> metrics as DashboardMetrics? } }
                ?: flowOf(null)
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    init {
        viewModelScope.launch {
            if (activeBusiness.value == null) {
                val id = repository.saveBusiness(
                    BusinessEntity(
                        name = "Default Business",
                        gstin = "27ABCDE1234F1Z5",
                        address = "Mumbai, India",
                        bankAccount = "XXXX1234",
                        upiId = "billing@upi",
                        invoicePrefix = "INV",
                        invoiceCounter = 1,
                        isActive = true
                    )
                )
                repository.setActiveBusiness(id)
            }
        }
    }
}
