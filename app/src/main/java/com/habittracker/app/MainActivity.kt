package com.habittracker.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.habittracker.app.ui.HabitViewModel
import com.habittracker.app.ui.screens.AddHabitScreen
import com.habittracker.app.ui.screens.HabitDetailScreen
import com.habittracker.app.ui.screens.HomeScreen
import com.habittracker.app.ui.theme.HabitTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            HabitTrackerTheme {
                HabitApp()
            }
        }
    }
}

@Composable
fun HabitApp() {
    val nav = rememberNavController()
    // One ViewModel for the whole app, so every screen sees the same data.
    val vm: HabitViewModel = viewModel()

    NavHost(navController = nav, startDestination = "home") {

        composable("home") {
            HomeScreen(
                vm = vm,
                onAddHabit = { nav.navigate("add") },
                onOpenHabit = { id -> nav.navigate("detail/$id") }
            )
        }

        composable("add") {
            AddHabitScreen(
                vm = vm,
                onDone = { nav.popBackStack() },
                onBack = { nav.popBackStack() }
            )
        }

        composable(
            route = "detail/{habitId}",
            arguments = listOf(navArgument("habitId") { type = NavType.LongType })
        ) { entry ->
            HabitDetailScreen(
                vm = vm,
                habitId = entry.arguments?.getLong("habitId") ?: 0L,
                onBack = { nav.popBackStack() }
            )
        }
    }
}
