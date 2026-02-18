package com.premiumbilling.presentation.reports

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.premiumbilling.domain.model.ReportMetrics
import com.premiumbilling.domain.repository.BillingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class ReportsViewModel @Inject constructor(
    repository: BillingRepository
) : ViewModel() {

    val metrics: StateFlow<ReportMetrics?> = repository.observeActiveBusiness()
        .flatMapLatest { business ->
            business?.let { repository.observeReportMetrics(it.id).map { it as ReportMetrics? } } ?: flowOf(null)
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)
}
