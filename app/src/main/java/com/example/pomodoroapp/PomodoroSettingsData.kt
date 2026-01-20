package com.example.pomodoroapp

data class PomodoroSettingsData(
    val workMinutes: Int = 25,
    val shortBreakMinutes: Int = 5,
    val longBreakMinutes: Int = 20,
    val rounds: Int = 4,

    val darkMode: Boolean = false,

    val notificationSound: String = "Default",
    val notificationBanner: Boolean = true,
    val autoStart: Boolean = false

)