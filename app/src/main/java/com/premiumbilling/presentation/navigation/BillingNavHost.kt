package com.premiumbilling.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.premiumbilling.presentation.ai.AiInsightsScreen
import com.premiumbilling.presentation.common.AppScaffold
import com.premiumbilling.presentation.customers.CustomerScreen
import com.premiumbilling.presentation.dashboard.DashboardScreen
import com.premiumbilling.presentation.expenses.ExpenseScreen
import com.premiumbilling.presentation.invoices.InvoiceScreen
import com.premiumbilling.presentation.products.ProductScreen
import com.premiumbilling.presentation.reports.ReportsScreen
import com.premiumbilling.presentation.settings.SettingsScreen

@Composable
fun BillingNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    AppScaffold(navController = navController) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = NavRoutes.Dashboard.route,
            modifier = modifier.padding(paddingValues)
        ) {
            composable(NavRoutes.Dashboard.route) { DashboardScreen() }
            composable(NavRoutes.Customers.route) { CustomerScreen() }
            composable(NavRoutes.Products.route) { ProductScreen() }
            composable(NavRoutes.Invoices.route) { InvoiceScreen() }
            composable(NavRoutes.Reports.route) { ReportsScreen() }
            composable(NavRoutes.Expenses.route) { ExpenseScreen() }
            composable(NavRoutes.AiInsights.route) { AiInsightsScreen() }
            composable(NavRoutes.Settings.route) { SettingsScreen() }
        }
    }
}
