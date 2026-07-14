package com.habittracker.app.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.time.LocalDate

/**
 * A habit the user wants to build, e.g. "Exercise", 3 times a week, for 6 months.
 */
@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    /** How many times per week the user aims to do this. 1..7 */
    val timesPerWeek: Int,
    /** How long the whole journey lasts, in months. */
    val durationMonths: Int,
    /** Day the habit started, stored as an epoch day. */
    val startEpochDay: Long,
    /** Index into HabitColors, purely cosmetic. */
    val colorIndex: Int = 0
) {
    val startDate: LocalDate get() = LocalDate.ofEpochDay(startEpochDay)
    val endDate: LocalDate get() = startDate.plusMonths(durationMonths.toLong())
}

/**
 * One check-in: habit X was done on day Y. At most one per habit per day.
 */
@Entity(
    tableName = "checks",
    indices = [Index(value = ["habitId", "epochDay"], unique = true)],
    foreignKeys = [
        ForeignKey(
            entity = Habit::class,
            parentColumns = ["id"],
            childColumns = ["habitId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class HabitCheck(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val habitId: Long,
    val epochDay: Long
)
