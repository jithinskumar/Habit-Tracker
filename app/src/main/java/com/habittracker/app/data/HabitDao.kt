package com.habittracker.app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {

    @Query("SELECT * FROM habits ORDER BY id ASC")
    fun observeHabits(): Flow<List<Habit>>

    @Query("SELECT * FROM checks")
    fun observeChecks(): Flow<List<HabitCheck>>

    @Insert
    suspend fun insertHabit(habit: Habit): Long

    @Update
    suspend fun updateHabit(habit: Habit)

    @Query("DELETE FROM habits WHERE id = :habitId")
    suspend fun deleteHabit(habitId: Long)

    @Query("SELECT COUNT(*) FROM checks WHERE habitId = :habitId AND epochDay = :epochDay")
    suspend fun checkCount(habitId: Long, epochDay: Long): Int

    @Insert
    suspend fun insertCheck(check: HabitCheck)

    @Query("DELETE FROM checks WHERE habitId = :habitId AND epochDay = :epochDay")
    suspend fun deleteCheck(habitId: Long, epochDay: Long)
}
