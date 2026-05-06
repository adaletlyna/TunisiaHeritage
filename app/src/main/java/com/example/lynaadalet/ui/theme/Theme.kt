package com.example.lynaadalet.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Gold,
    onPrimary = DarkBlue,
    secondary = LightBluAccent,
    onSecondary = Color.White,
    tertiary = SandBeige,
    onTertiary = DarkBlue,
    background = DarkBlue,
    onBackground = SandBeige,
    surface = Color(0xFF2C3E50),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF34495E),
    onSurfaceVariant = SandBeige
)

private val LightColorScheme = lightColorScheme(
    primary = DarkBlue,
    onPrimary = Color.White,
    secondary = LightBluAccent,
    onSecondary = Color.White,
    tertiary = Gold,
    onTertiary = DarkBlue,
    background = SandBeige,
    onBackground = DarkBlue,
    surface = Color(0xFFF5F1ED),
    onSurface = DarkBlue,
    surfaceVariant = Color(0xFFE0D8D0),
    onSurfaceVariant = DarkBlue
)

@Composable
fun LynaAdaletTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
