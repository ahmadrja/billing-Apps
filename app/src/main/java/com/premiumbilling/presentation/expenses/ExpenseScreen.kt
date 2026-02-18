package com.premiumbilling.presentation.expenses

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ExpenseScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Expense Management", style = MaterialTheme.typography.headlineSmall)
        Text("Track categories and monthly expense trends.")
    }
}
