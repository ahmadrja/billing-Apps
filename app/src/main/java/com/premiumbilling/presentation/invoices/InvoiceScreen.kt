package com.premiumbilling.presentation.invoices

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun InvoiceScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Billing System", style = MaterialTheme.typography.headlineSmall)
        Text("GST/Non-GST invoices, returns, partial payments and payment modes.")
    }
}
