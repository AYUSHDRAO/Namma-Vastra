package com.nammavastra.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun WeaverStoryScreen(innerPadding: PaddingValues) {
    val sections = listOf(
        "History of Ilkal Sarees" to "Ilkal sarees carry iconic contrast pallus and temple-inspired motifs rooted in Karnataka weaving traditions.",
        "History of Molakalmuru Sarees" to "Molakalmuru sarees are known for silk richness, zari details and elegant drape structures.",
        "Artisan Stories" to "Each weave reflects family memory, refined skill and modern adaptation.",
        "Importance of Handloom" to "Handloom sustains livelihoods, preserves culture and supports conscious fashion."
    )
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(innerPadding),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("Weaver's Story", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold) }
        items(sections) { section ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(section.first, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                    Text(section.second)
                }
            }
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Text(
                    "\"When a weaver ties a knot, tradition ties itself to the future.\"",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}
