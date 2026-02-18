package com.premiumbilling.presentation.ai

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.premiumbilling.domain.model.AiInsight

@Composable
fun AiInsightsScreen() {
    val insights = listOf(
        AiInsight("Top product recommendation", "UPI QR stand shows high conversion in evenings.", "INFO"),
        AiInsight("Low stock prediction", "Refill thermal paper in 3 days based on usage trend.", "MEDIUM")
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("AI Premium Insights", style = MaterialTheme.typography.headlineSmall) }
        items(insights.size) { index ->
            val item = insights[index]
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
