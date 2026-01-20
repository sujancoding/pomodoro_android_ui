package com.example.pomodoroapp

data class PomodoroUiState(
    val phase: PomodoroPhase = PomodoroPhase.FOCUS,
    val isRunning: Boolean = false,
    val currentRound: Int = 1,

    val totalSeconds: Int = 25 * 60,
    val remainingSeconds: Int = 25 * 60
)