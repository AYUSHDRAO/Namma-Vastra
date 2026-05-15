package com.nammavastra.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    val show = remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        show.value = true
        delay(1800)
        onTimeout()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.linearGradient(listOf(Color(0xFF4A1F2B), Color(0xFF8E4A3A), Color(0xFFD69E6A))))
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        AnimatedVisibility(visible = show.value, enter = fadeIn()) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Namma-Vastra", style = MaterialTheme.typography.headlineLarge, color = Color.White, fontWeight = FontWeight.Bold)
                Text(
                    "Weaving Tradition into Modern Fashion",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color(0xFFFFF1DF),
                    textAlign = TextAlign.Start
                )
            }
        }
    }
}
