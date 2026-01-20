package com.example.pomodoroapp

data class PomodoroSettings(
    val workMinutes: Int = 25,
    val shortBreakMinutes: Int = 5,
    val longBreakMinutes: Int = 20,
    val rounds: Int = 4
)