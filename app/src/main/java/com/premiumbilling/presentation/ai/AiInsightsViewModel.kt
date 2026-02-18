package com.premiumbilling.presentation.ai

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.premiumbilling.domain.model.AiInsight
import com.premiumbilling.domain.repository.BillingRepository
import com.premiumbilling.domain.usecase.GenerateAiInsightsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class AiInsightsViewModel @Inject constructor(
    repository: BillingRepository,
    generateAiInsightsUseCase: GenerateAiInsightsUseCase
) : ViewModel() {

    val insights: StateFlow<List<AiInsight>> = repository.observeActiveBusiness()
        .flatMapLatest { business ->
            business?.let {
                repository.observeDashboardMetrics(it.id).map { metrics -> generateAiInsightsUseCase(metrics) }
            } ?: flowOf(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
}
