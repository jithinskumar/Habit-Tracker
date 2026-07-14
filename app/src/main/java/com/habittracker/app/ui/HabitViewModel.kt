package com.habittracker.app.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.habittracker.app.data.Habit
import com.habittracker.app.data.HabitDatabase
import com.habittracker.app.data.HabitRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

class HabitViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = HabitRepository(HabitDatabase.get(app).habitDao())

    val habits: StateFlow<List<HabitStats>> =
        combine(repo.observeHabits(), repo.observeChecks()) { habits, checks ->
            val today = LocalDate.now()
            val byHabit = checks.groupBy { it.habitId }
            habits.map { habit ->
                val days = byHabit[habit.id]
                    .orEmpty()
                    .map { LocalDate.ofEpochDay(it.epochDay) }
                    .toSet()
                HabitStats(habit = habit, checkedDays = days, today = today)
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun habit(id: Long): StateFlow<HabitStats?> =
        habits.map { list -> list.firstOrNull { it.habit.id == id } }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun addHabit(name: String, timesPerWeek: Int, durationMonths: Int, colorIndex: Int) {
        viewModelScope.launch {
            repo.addHabit(name, timesPerWeek, durationMonths, colorIndex)
        }
    }

    fun updateHabit(habit: Habit) {
        viewModelScope.launch { repo.updateHabit(habit) }
    }

    fun toggle(habitId: Long, date: LocalDate = LocalDate.now()) {
        viewModelScope.launch { repo.toggleCheck(habitId, date) }
    }

    fun deleteHabit(habitId: Long) {
        viewModelScope.launch { repo.deleteHabit(habitId) }
    }
}
