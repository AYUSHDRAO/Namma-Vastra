package com.nammavastra.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nammavastra.app.data.model.ComplexityLevel
import com.nammavastra.app.viewmodel.MaterialCostingViewModel

@Composable
fun MaterialCostingScreen(innerPadding: PaddingValues, vm: MaterialCostingViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(innerPadding),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("Material Costing", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold) }
        item { OutlinedTextField(state.materialCost, vm::setMaterial, label = { Text("Material cost") }, modifier = Modifier.fillMaxWidth()) }
        item { OutlinedTextField(state.dyeCost, vm::setDye, label = { Text("Dye cost") }, modifier = Modifier.fillMaxWidth()) }
        item { OutlinedTextField(state.laborHours, vm::setLabor, label = { Text("Labor hours") }, modifier = Modifier.fillMaxWidth()) }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                ComplexityLevel.entries.forEach {
                    FilterChip(selected = state.complexity == it, onClick = { vm.setComplexity(it) }, label = { Text(it.name) })
                }
            }
        }
        item { Button(onClick = vm::calculate, modifier = Modifier.fillMaxWidth()) { Text("Calculate Price") } }
        state.result?.let { result ->
            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Fair Retail Price: Rs. ${"%.2f".format(result.fairRetailPrice)}", fontWeight = FontWeight.SemiBold)
                        Text("Suggested Boutique Price: Rs. ${"%.2f".format(result.suggestedBoutiquePrice)}", fontWeight = FontWeight.SemiBold)
                        Text("Estimated Profit Margin: Rs. ${"%.2f".format(result.estimatedProfitMargin)}", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}
