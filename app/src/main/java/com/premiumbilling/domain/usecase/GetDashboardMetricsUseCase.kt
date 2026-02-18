package com.premiumbilling.domain.usecase

import com.premiumbilling.domain.model.DashboardMetrics
import com.premiumbilling.domain.repository.BillingRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetDashboardMetricsUseCase @Inject constructor(
    private val repository: BillingRepository
) {
    operator fun invoke(businessId: Long): Flow<DashboardMetrics> = repository.observeDashboardMetrics(businessId)
}
