package com.premiumbilling.presentation.products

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
fun ProductScreen(viewModel: ProductViewModel = hiltViewModel()) {
    var name by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("General") }
    var hsn by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("0") }
    var stock by remember { mutableStateOf("0") }
    var gst by remember { mutableStateOf("18") }

    val products = viewModel.products.collectAsStateWithLifecycle().value

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("Product & Inventory", style = MaterialTheme.typography.headlineSmall) }
        item {
            Card {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(name, { name = it }, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(category, { category = it }, label = { Text("Category") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(hsn, { hsn = it }, label = { Text("HSN/SAC") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(price, { price = it }, label = { Text("Selling Price") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(stock, { stock = it }, label = { Text("Stock Qty") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(gst, { gst = it }, label = { Text("GST %") }, modifier = Modifier.fillMaxWidth())
                    Button(onClick = {
                        viewModel.addProduct(
                            name = name,
                            category = category,
                            sellingPrice = price.toDoubleOrNull() ?: 0.0,
                            stock = stock.toDoubleOrNull() ?: 0.0,
                            gst = gst.toDoubleOrNull() ?: 0.0,
                            hsn = hsn
                        )
                        name = ""; hsn = ""; price = "0"; stock = "0"; gst = "18"
                    }, modifier = Modifier.fillMaxWidth()) {
                        Text("Add Product")
                    }
                }
            }
        }

        if (products.isEmpty()) {
            item { Text("No products yet.") }
        } else {
            items(products, key = { it.id }) { product ->
                Card {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(product.name, style = MaterialTheme.typography.titleMedium)
                            TextButton(onClick = { viewModel.deleteProduct(product.id) }) { Text("Delete") }
                        }
                        Text("Stock: ${product.stockQty}")
                        Text("Price: ₹${product.sellingPrice} | GST: ${product.gstPercent}%")
                    }
                }
            }
        }
    }
}
