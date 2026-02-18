package com.premiumbilling.presentation.common

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.premiumbilling.presentation.navigation.NavRoutes

private data class BottomDestination(
    val route: NavRoutes,
    val label: String,
    val icon: @Composable () -> Unit
)

@Composable
fun AppScaffold(navController: NavHostController, content: @Composable (PaddingValues) -> Unit) {
    val destinations = listOf(
        BottomDestination(NavRoutes.Dashboard, "Dash") { Icon(Icons.Outlined.Analytics, contentDescription = null) },
        BottomDestination(NavRoutes.Customers, "Customers") { Icon(Icons.Outlined.People, contentDescription = null) },
        BottomDestination(NavRoutes.Products, "Products") { Icon(Icons.Outlined.Inventory2, contentDescription = null) },
        BottomDestination(NavRoutes.Invoices, "Invoices") { Icon(Icons.Outlined.ReceiptLong, contentDescription = null) },
        BottomDestination(NavRoutes.Expenses, "Expenses") { Icon(Icons.Outlined.Payments, contentDescription = null) },
        BottomDestination(NavRoutes.Reports, "Reports") { Icon(Icons.Outlined.Analytics, contentDescription = null) },
        BottomDestination(NavRoutes.AiInsights, "AI") { Icon(Icons.Outlined.AutoAwesome, contentDescription = null) },
        BottomDestination(NavRoutes.Settings, "Settings") { Icon(Icons.Outlined.Settings, contentDescription = null) }
    )
    val current = navController.currentBackStackEntryAsState().value?.destination?.route

    Scaffold(bottomBar = {
        NavigationBar(modifier = androidx.compose.ui.Modifier.horizontalScroll(rememberScrollState())) {
            destinations.forEach { destination ->
                NavigationBarItem(
                    selected = current == destination.route.route,
                    onClick = {
                        navController.navigate(destination.route.route) {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            restoreState = true
                            launchSingleTop = true
                        }
                    },
                    icon = destination.icon,
                    label = { Text(destination.label) }
                )
            }
        }
    }) { paddingValues ->
        content(paddingValues)
    }
}
