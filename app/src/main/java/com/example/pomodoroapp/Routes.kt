package com.example.pomodoroapp

sealed class Routes(val route: String) {
    data object Timer : Routes("timer")
    data object Settings : Routes("settings")
}
