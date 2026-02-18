package com.premiumbilling.presentation.customers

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
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun CustomerScreen(viewModel: CustomerViewModel = hiltViewModel()) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var gst by remember { mutableStateOf("") }
    var creditLimit by remember { mutableStateOf("0") }
    val customers = viewModel.customers.collectAsStateWithLifecycle().value

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("Customer Management", style = MaterialTheme.typography.headlineSmall) }
        item {
            Card {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Customer Name") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = gst, onValueChange = { gst = it }, label = { Text("GSTIN (optional)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = creditLimit, onValueChange = { creditLimit = it }, label = { Text("Credit Limit") }, modifier = Modifier.fillMaxWidth())
                    Button(onClick = {
                        viewModel.addCustomer(name, phone, gst, creditLimit.toDoubleOrNull() ?: 0.0)
                        name = ""; phone = ""; gst = ""; creditLimit = "0"
                    }, modifier = Modifier.fillMaxWidth()) {
                        Text("Add Customer")
                    }
                }
            }
        }

        if (customers.isEmpty()) {
            item { Text("No customers yet.") }
        } else {
            items(customers, key = { it.id }) { customer ->
                Card {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(customer.name, style = MaterialTheme.typography.titleMedium)
                            TextButton(onClick = { viewModel.deleteCustomer(customer.id) }) { Text("Delete") }
                        }
                        Text("Phone: ${customer.phone}")
                        Text("Outstanding: ₹${"%.2f".format(customer.outstandingBalance)}")
                    }
                }
            }
        }
    }
}
