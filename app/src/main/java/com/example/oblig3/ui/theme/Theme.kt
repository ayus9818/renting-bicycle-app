package com.example.oblig3.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = BrownPrimary,
    onPrimary = BrownOnPrimary,
    background = CreamBackground,
    onBackground = SoftText,
    surface = CreamBackground,
    onSurface = SoftText
)

@Composable
fun Oblig3Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        content = content
    )
}