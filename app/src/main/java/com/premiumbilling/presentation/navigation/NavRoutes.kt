package com.premiumbilling.presentation.navigation

sealed class NavRoutes(val route: String) {
    data object Dashboard : NavRoutes("dashboard")
    data object Customers : NavRoutes("customers")
    data object Products : NavRoutes("products")
    data object Invoices : NavRoutes("invoices")
    data object Reports : NavRoutes("reports")
    data object Expenses : NavRoutes("expenses")
    data object Settings : NavRoutes("settings")
    data object AiInsights : NavRoutes("ai_insights")
}
