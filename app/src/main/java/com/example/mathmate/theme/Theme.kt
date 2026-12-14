package com.example.mathmate.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = GreenAccent,
    secondary = PurpleAccent,
    tertiary = BlueAccent,
    background = Background,
    surface = CardBackground,
    onPrimary = Background,
    onSecondary = White,
    onTertiary = Background,
    onBackground = White,
    onSurface = White,
    error = RedAccent,
    onError = White
)

@Composable
fun MathMateTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
