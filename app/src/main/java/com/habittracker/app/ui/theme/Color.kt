package com.habittracker.app.ui.theme

import androidx.compose.ui.graphics.Color

val Ink = Color(0xFF14211E)
val Mist = Color(0xFFF4F6F5)
val Card = Color(0xFFFFFFFF)
val Muted = Color(0xFF6B7B76)
val Line = Color(0xFFE2E7E5)

val Teal = Color(0xFF1F6F5C)
val TealSoft = Color(0xFFD8ECE6)

/** Palette a habit can be tagged with. Index maps to Habit.colorIndex. */
val HabitColors = listOf(
    Color(0xFF1F6F5C), // teal
    Color(0xFFD97706), // amber
    Color(0xFF2563EB), // blue
    Color(0xFFDB2777), // pink
    Color(0xFF7C3AED), // violet
    Color(0xFF059669)  // emerald
)

fun habitColor(index: Int): Color = HabitColors[index.mod(HabitColors.size)]
