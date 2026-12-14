package com.example.mathmate.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Surfaces
val Background = Color(0xFF0B1020)
val BackgroundTop = Color(0xFF151B3A)
val CardBackground = Color(0xFF171D36)
val CardElevated = Color(0xFF212A4D)
val White = Color(0xFFFFFFFF)
val MutedText = Color(0xFFA3ACCB)

// Accents
val GreenAccent = Color(0xFF2EE6A6)
val PurpleAccent = Color(0xFF8B5CF6)
val BlueAccent = Color(0xFF38BDF8)
val OrangeAccent = Color(0xFFFFB020)
val RedAccent = Color(0xFFFF5C7A)

val ScreenGradient = Brush.verticalGradient(listOf(BackgroundTop, Background))

fun accentBrush(color: Color) = Brush.horizontalGradient(listOf(color, color.copy(alpha = 0.72f)))
