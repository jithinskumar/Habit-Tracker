package com.habittracker.app.ui

import com.habittracker.app.data.Habit
import java.time.LocalDate
import java.time.temporal.ChronoUnit

/**
 * A habit plus everything the UI wants to know about how it is going.
 * All of it is derived from the raw check-in days, so nothing can drift out of sync.
 */
data class HabitStats(
    val habit: Habit,
    val checkedDays: Set<LocalDate>,
    val today: LocalDate
) {
    /** Monday of the current week. */
    val weekStart: LocalDate = today.minusDays((today.dayOfWeek.value - 1).toLong())

    val currentWeekDays: List<LocalDate> = (0..6).map { weekStart.plusDays(it.toLong()) }

    val doneToday: Boolean = today in checkedDays

    val thisWeekCount: Int = countInWeek(weekStart)

    val weeklyGoal: Int = habit.timesPerWeek

    val weekGoalMet: Boolean = thisWeekCount >= weeklyGoal

    val weekProgress: Float =
        (thisWeekCount.toFloat() / weeklyGoal.coerceAtLeast(1)).coerceIn(0f, 1f)

    /** Total weeks in the whole journey, at least 1. */
    val totalWeeks: Int =
        ChronoUnit.WEEKS.between(habit.startDate, habit.endDate).toInt().coerceAtLeast(1)

    /** How many check-ins the whole journey asks for. */
    val totalGoal: Int = totalWeeks * weeklyGoal

    val totalDone: Int = checkedDays.size

    val overallProgress: Float =
        (totalDone.toFloat() / totalGoal.coerceAtLeast(1)).coerceIn(0f, 1f)

    val daysRemaining: Long =
        ChronoUnit.DAYS.between(today, habit.endDate).coerceAtLeast(0)

    val finished: Boolean = !today.isBefore(habit.endDate)

    /**
     * Consecutive weeks where the weekly goal was met, counting backwards.
     * The current week only counts once its goal is actually met, so an
     * in-progress week never breaks a streak.
     */
    val weekStreak: Int = run {
        var streak = 0
        var offset = 0
        while (true) {
            val start = weekStart.minusWeeks(offset.toLong())
            if (start.isBefore(habit.startDate.minusDays(6))) break
            val met = countInWeek(start) >= weeklyGoal
            if (met) {
                streak++
            } else if (offset > 0) {
                break
            }
            offset++
            if (offset > 520) break // hard stop, 10 years
        }
        streak
    }

    /** Check-in count for the 7 days starting at [start]. */
    fun countInWeek(start: LocalDate): Int {
        val end = start.plusDays(7)
        return checkedDays.count { !it.isBefore(start) && it.isBefore(end) }
    }

    /** The last [weeks] weeks, oldest first, as (weekStart, checkCount). */
    fun recentWeeks(weeks: Int): List<Pair<LocalDate, Int>> =
        (weeks - 1 downTo 0).map { back ->
            val start = weekStart.minusWeeks(back.toLong())
            start to countInWeek(start)
        }
}
