package com.habittracker.app.data

import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class HabitRepository(private val dao: HabitDao) {

    fun observeHabits(): Flow<List<Habit>> = dao.observeHabits()

    fun observeChecks(): Flow<List<HabitCheck>> = dao.observeChecks()

    suspend fun addHabit(
        name: String,
        timesPerWeek: Int,
        durationMonths: Int,
        colorIndex: Int,
        start: LocalDate = LocalDate.now()
    ) {
        dao.insertHabit(
            Habit(
                name = name.trim(),
                timesPerWeek = timesPerWeek,
                durationMonths = durationMonths,
                startEpochDay = start.toEpochDay(),
                colorIndex = colorIndex
            )
        )
    }

    suspend fun updateHabit(habit: Habit) = dao.updateHabit(habit)

    suspend fun deleteHabit(habitId: Long) = dao.deleteHabit(habitId)

    /** Marks the habit done on [date], or un-marks it if it was already done. */
    suspend fun toggleCheck(habitId: Long, date: LocalDate) {
        val day = date.toEpochDay()
        if (dao.checkCount(habitId, day) > 0) {
            dao.deleteCheck(habitId, day)
        } else {
            dao.insertCheck(HabitCheck(habitId = habitId, epochDay = day))
        }
    }
}
