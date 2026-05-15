package com.nammavastra.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nammavastra.app.ui.navigation.Route

@Composable
fun HomeScreen(innerPadding: PaddingValues, onNavigate: (String) -> Unit) {
    val cards = listOf(
        Triple("Trend Board", "See modern palettes and boutique trend curation.", Route.Trends.value),
        Triple("Loom Gallery", "Upload loom-fresh sarees and meet buyers.", Route.Gallery.value),
        Triple("Material Costing", "Calculate fair retail and boutique prices.", Route.Costing.value),
        Triple("Weaver's Story", "Preserve Ilkal and Molakalmuru heritage.", Route.Story.value)
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("Namma-Vastra", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold) }
        item { Text("Weaver-to-Market Trend Guide", style = MaterialTheme.typography.titleMedium) }
        items(cards) { card ->
            Card(onClick = { onNavigate(card.third) }, modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.linearGradient(listOf(Color(0xFF7A2F4A), Color(0xFFB76E49))))
                        .padding(16.dp)
                ) {
                    Text(card.first, color = Color.White, style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(6.dp))
                    Text(card.second, color = Color.White)
                }
            }
        }
    }
}
