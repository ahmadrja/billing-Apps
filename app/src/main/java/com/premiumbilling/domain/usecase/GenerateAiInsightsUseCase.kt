package com.premiumbilling.domain.usecase

import com.premiumbilling.domain.model.AiInsight
import com.premiumbilling.domain.model.DashboardMetrics
import javax.inject.Inject

class GenerateAiInsightsUseCase @Inject constructor() {
    operator fun invoke(metrics: DashboardMetrics): List<AiInsight> {
        val insights = mutableListOf<AiInsight>()
        if (metrics.receivables > metrics.totalSales * 0.25) {
            insights += AiInsight("High receivables", "Pending collections exceed 25% of sales. Trigger payment reminders.", "HIGH")
        }
        if (metrics.lowStockCount > 0) {
            insights += AiInsight("Restock recommendation", "${metrics.lowStockCount} items are near low-stock threshold.", "MEDIUM")
        }
        val profit = metrics.totalSales - metrics.totalExpenses
        insights += AiInsight("Monthly summary", "Estimated operating profit: ₹${"%.2f".format(profit)}", "INFO")
        return insights
    }
}
