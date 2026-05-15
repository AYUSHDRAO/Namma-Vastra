package com.nammavastra.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = SilkRose,
    secondary = EarthClay,
    tertiary = SandGold,
    background = CreamBackground,
    surface = Color(0xFFFFF4EA)
)

private val DarkColorScheme = darkColorScheme(
    primary = SandGold,
    secondary = EarthClay,
    tertiary = SilkRose,
    background = DarkLoom,
    surface = Color(0xFF312125)
)

@Composable
fun NammaVastraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = NammaTypography,
        content = content
    )
}
