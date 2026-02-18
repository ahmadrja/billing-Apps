package com.premiumbilling.presentation.invoices

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun InvoiceScreen(viewModel: InvoiceViewModel = hiltViewModel()) {
    val customers = viewModel.customers.collectAsStateWithLifecycle().value
    val products = viewModel.products.collectAsStateWithLifecycle().value
    val invoices = viewModel.invoices.collectAsStateWithLifecycle().value

    var qty by remember { mutableStateOf("1") }
    var paid by remember { mutableStateOf("0") }
    var interState by remember { mutableStateOf(false) }

    val selectedCustomer = customers.firstOrNull()
    val selectedProduct = products.firstOrNull()

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("Billing Engine", style = MaterialTheme.typography.headlineSmall) }
        item {
            Card {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Customer: ${selectedCustomer?.name ?: "Add customer first"}")
                    Text("Product: ${selectedProduct?.name ?: "Add product first"}")
                    OutlinedTextField(qty, { qty = it }, label = { Text("Quantity") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(paid, { paid = it }, label = { Text("Paid Amount") }, modifier = Modifier.fillMaxWidth())
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Inter-state invoice")
                        Switch(checked = interState, onCheckedChange = { interState = it })
                    }
                    Button(
                        onClick = {
                            if (selectedCustomer != null && selectedProduct != null) {
                                viewModel.createSimpleInvoice(
                                    customerId = selectedCustomer.id,
                                    productId = selectedProduct.id,
                                    quantity = qty.toDoubleOrNull() ?: 1.0,
                                    paidAmount = paid.toDoubleOrNull() ?: 0.0,
                                    isInterState = interState
                                )
                            }
                        },
                        enabled = selectedCustomer != null && selectedProduct != null,
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Create Invoice") }
                }
            }
        }

        items(invoices, key = { it.id }) { invoice ->
            Card {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("${invoice.invoiceNumber} • ${invoice.status}", style = MaterialTheme.typography.titleMedium)
                    Text("Total: ₹${"%.2f".format(invoice.grandTotal)}")
                    Text("Due: ₹${"%.2f".format(invoice.dueAmount)}")
                }
            }
        }
    }
}
