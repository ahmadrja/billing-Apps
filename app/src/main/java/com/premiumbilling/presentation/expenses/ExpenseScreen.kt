package com.premiumbilling.presentation.expenses

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
fun ExpenseScreen(viewModel: ExpenseViewModel = hiltViewModel()) {
    var category by remember { mutableStateOf("General") }
    var amount by remember { mutableStateOf("0") }
    var note by remember { mutableStateOf("") }

    val expenses = viewModel.expenses.collectAsStateWithLifecycle().value

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("Expense Management", style = MaterialTheme.typography.headlineSmall) }
        item {
            Card {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(category, { category = it }, label = { Text("Category") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(amount, { amount = it }, label = { Text("Amount") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(note, { note = it }, label = { Text("Note") }, modifier = Modifier.fillMaxWidth())
                    Button(onClick = {
                        viewModel.addExpense(category, amount.toDoubleOrNull() ?: 0.0, note)
                        amount = "0"; note = ""
                    }, modifier = Modifier.fillMaxWidth()) { Text("Add Expense") }
                }
            }
        }

        items(expenses, key = { it.id }) { expense ->
            Card {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(expense.category, style = MaterialTheme.typography.titleMedium)
                    Text("₹${"%.2f".format(expense.amount)}")
                    if (expense.note.isNotBlank()) Text(expense.note)
                }
            }
        }
    }
}
