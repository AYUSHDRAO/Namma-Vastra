package com.nammavastra.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.nammavastra.app.viewmodel.TrendBoardViewModel
import com.nammavastra.app.viewmodel.UiState

@Composable
fun TrendBoardScreen(innerPadding: PaddingValues, vm: TrendBoardViewModel) {
    val state by vm.state.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(innerPadding),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("Trend Board", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            if (vm.isDemoMode) {
                Text("Demo mode: showing sample trend data", style = MaterialTheme.typography.bodySmall)
            }
        }

        when (val ui = state) {
            UiState.Loading -> item { CircularProgressIndicator() }
            is UiState.Error -> item {
                Column {
                    Text(ui.message, color = MaterialTheme.colorScheme.error)
                    Button(onClick = vm::fetch) { Text("Retry") }
                }
            }
            is UiState.Success -> {
                if (ui.data.isEmpty()) item { Text("No trends available yet.") }
                items(ui.data, key = { it.id.ifBlank { it.title } }) { item ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            AsyncImage(
                                model = item.imageUrl.takeIf { it.isNotBlank() },
                                contentDescription = item.title.ifBlank { "Trend image" },
                                modifier = Modifier.fillMaxWidth().height(210.dp),
                                contentScale = ContentScale.Crop
                            )
                            Text(item.title.ifBlank { "Untitled Trend" }, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                            Text(item.description.ifBlank { "No description available." })
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                if (item.palette.isEmpty()) {
                                    Text("No palette")
                                } else {
                                    item.palette.forEach { hex ->
                                        val color = runCatching { Color(android.graphics.Color.parseColor(hex)) }
                                            .getOrDefault(MaterialTheme.colorScheme.primary)
                                        Card(modifier = Modifier.height(22.dp).weight(1f)) {
                                            Spacer(Modifier.fillMaxWidth().background(color))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
