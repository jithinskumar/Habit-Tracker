package com.habittracker.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val LightColors = lightColorScheme(
    primary = Teal,
    onPrimary = Color.White,
    primaryContainer = TealSoft,
    onPrimaryContainer = Ink,
    background = Mist,
    onBackground = Ink,
    surface = Card,
    onSurface = Ink,
    surfaceVariant = Mist,
    onSurfaceVariant = Muted,
    outline = Line
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF6FD3B6),
    onPrimary = Color(0xFF06231C),
    primaryContainer = Color(0xFF14463A),
    onPrimaryContainer = Color(0xFFDDF3EC),
    background = Color(0xFF101614),
    onBackground = Color(0xFFE7EDEB),
    surface = Color(0xFF1A2220),
    onSurface = Color(0xFFE7EDEB),
    surfaceVariant = Color(0xFF232D2A),
    onSurfaceVariant = Color(0xFFA6B5B0),
    outline = Color(0xFF33403C)
)

private val AppTypography = Typography(
    headlineSmall = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.SemiBold),
    titleMedium = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.SemiBold),
    bodyMedium = TextStyle(fontSize = 15.sp),
    bodySmall = TextStyle(fontSize = 13.sp),
    labelSmall = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.Medium)
)

@Composable
fun HabitTrackerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        content = content
    )
}
