package com.premiumbilling.presentation.reports

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ReportsScreen(viewModel: ReportsViewModel = hiltViewModel()) {
    val metrics = viewModel.metrics.collectAsStateWithLifecycle().value

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item { Text("Reports & Analytics", style = MaterialTheme.typography.headlineSmall) }
        if (metrics == null) {
            item { Text("No report data available yet.") }
        } else {
            item { Metric("Today's Sales", metrics.todaySales) }
            item { Metric("Monthly Sales", metrics.monthlySales) }
            item { Metric("Total Sales", metrics.totalSales) }
            item { Metric("Total Expense", metrics.totalExpenses) }
            item { Metric("Profit", metrics.totalProfit) }
            item { Metric("Pending Payments", metrics.receivables) }
            item { Text("Total Invoices: ${metrics.totalInvoices}") }
        }
    }
}

@Composable
private fun Metric(label: String, value: Double) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(label)
            Text("₹${"%.2f".format(value)}", style = MaterialTheme.typography.titleMedium)
        }
    }
}
