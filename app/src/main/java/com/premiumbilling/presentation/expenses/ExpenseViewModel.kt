package com.premiumbilling.presentation.expenses

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.premiumbilling.data.local.entity.ExpenseEntity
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
class ExpenseViewModel @Inject constructor(
    private val repository: BillingRepository
) : ViewModel() {

    private val activeBusiness = repository.observeActiveBusiness()
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    val expenses: StateFlow<List<ExpenseEntity>> = activeBusiness
        .flatMapLatest { business ->
            business?.let { repository.observeExpenses(it.id) } ?: flowOf(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun addExpense(category: String, amount: Double, note: String) {
        val businessId = activeBusiness.value?.id ?: return
        if (amount <= 0.0) return
        viewModelScope.launch {
            repository.saveExpense(
                ExpenseEntity(
                    businessId = businessId,
                    category = category.ifBlank { "General" },
                    amount = amount,
                    note = note,
                    createdAtEpochMs = System.currentTimeMillis()
                )
            )
        }
    }
}
