package com.premiumbilling.presentation.ai

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun AiInsightsScreen(viewModel: AiInsightsViewModel = hiltViewModel()) {
    val insights = viewModel.insights.collectAsStateWithLifecycle().value

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("AI Premium Insights", style = MaterialTheme.typography.headlineSmall) }
        if (insights.isEmpty()) {
            item { Text("No insights yet. Start billing to generate intelligence.") }
        } else {
            items(insights) { item ->
                Card {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(item.title, style = MaterialTheme.typography.titleMedium)
                        Text(item.description)
                        Text(item.severity, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}
