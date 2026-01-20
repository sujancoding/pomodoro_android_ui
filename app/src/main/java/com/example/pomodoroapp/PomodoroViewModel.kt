package com.example.pomodoroapp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PomodoroViewModel(app: Application) : AndroidViewModel(app) {

    private fun triggerCompletionAlert() {
        val context = getApplication<Application>().applicationContext

        val message = when (_uiState.value.phase) {
            PomodoroPhase.FOCUS -> "Focus completed! Take a short break ✅"
            PomodoroPhase.SHORT_BREAK -> "Break finished! Start focusing 💪"
            PomodoroPhase.LONG_BREAK -> "Long break completed! New session 🚀"
        }

        // ✅ Notification ON/OFF (from DataStore)
        if (settingsData.notificationBanner) {
            NotificationHelper.showNotification(
                context = context,
                title = "Pomodoro",
                message = message
            )
        }

        // ✅ Sound (Default for now)
        SoundPlayer.playSound(context, settingsData.notificationSound)

    }

    private val repo = SettingsRepository(app.applicationContext)

    private var settingsData = PomodoroSettingsData()

    private val _uiState = MutableStateFlow(
        PomodoroUiState(
            totalSeconds = 25 * 60,
            remainingSeconds = 25 * 60,
            currentRound = 1
        )
    )
    val uiState: StateFlow<PomodoroUiState> = _uiState

    private var timerJob: Job? = null

    init {
        // ✅ Listen settings changes automatically from DataStore
        viewModelScope.launch {
            repo.settingsFlow.collect { data ->
                settingsData = data

                // ✅ If timer is NOT running, update current phase time
                // (So settings changes reflect immediately when user changes sliders)
                if (!_uiState.value.isRunning) {
                    reset()
                }
            }
        }
    }

    fun start() {
        if (_uiState.value.isRunning) return

        _uiState.value = _uiState.value.copy(isRunning = true)

        timerJob = viewModelScope.launch {
            while (_uiState.value.isRunning && _uiState.value.remainingSeconds > 0) {
                delay(1000)
                _uiState.value = _uiState.value.copy(
                    remainingSeconds = _uiState.value.remainingSeconds - 1
                )
            }

            if (_uiState.value.remainingSeconds == 0) {

                // Stop current timer
                _uiState.value = _uiState.value.copy(isRunning = false)

                // Alert user
                triggerCompletionAlert()

                // Move next phase
                goNextPhase()

                // ✅ Auto start next phase if enabled
                if (settingsData.autoStart) {
                    start()
                }
            }

        }
    }

    fun pause() {
        _uiState.value = _uiState.value.copy(isRunning = false)
        timerJob?.cancel()
        timerJob = null
    }

    fun reset() {
        pause()
        val newTotal = getPhaseSeconds(_uiState.value.phase)
        _uiState.value = _uiState.value.copy(
            totalSeconds = newTotal,
            remainingSeconds = newTotal
        )
    }

    fun skip() {
        pause()
        goNextPhase()
    }

    private fun goNextPhase() {
        val state = _uiState.value

        when (state.phase) {

            PomodoroPhase.FOCUS -> {
                // Focus finished -> Short Break
                val nextPhase = PomodoroPhase.SHORT_BREAK
                val seconds = getPhaseSeconds(nextPhase)

                _uiState.value = state.copy(
                    phase = nextPhase,
                    totalSeconds = seconds,
                    remainingSeconds = seconds
                )
            }

            PomodoroPhase.SHORT_BREAK -> {
                // Short break finished -> either next Focus OR Long Break
                val isLastRound = state.currentRound >= settingsData.rounds

                if (isLastRound) {
                    val nextPhase = PomodoroPhase.LONG_BREAK
                    val seconds = getPhaseSeconds(nextPhase)

                    _uiState.value = state.copy(
                        phase = nextPhase,
                        totalSeconds = seconds,
                        remainingSeconds = seconds
                    )
                } else {
                    val nextPhase = PomodoroPhase.FOCUS
                    val seconds = getPhaseSeconds(nextPhase)

                    _uiState.value = state.copy(
                        phase = nextPhase,
                        currentRound = state.currentRound + 1,
                        totalSeconds = seconds,
                        remainingSeconds = seconds
                    )
                }
            }

            PomodoroPhase.LONG_BREAK -> {
                // Long break finished -> restart again from Focus round 1
                val nextPhase = PomodoroPhase.FOCUS
                val seconds = getPhaseSeconds(nextPhase)

                _uiState.value = state.copy(
                    phase = nextPhase,
                    currentRound = 1,
                    totalSeconds = seconds,
                    remainingSeconds = seconds
                )
            }
        }
    }

    private fun getPhaseSeconds(phase: PomodoroPhase): Int {
        return when (phase) {
            PomodoroPhase.FOCUS -> settingsData.workMinutes * 60
            PomodoroPhase.SHORT_BREAK -> settingsData.shortBreakMinutes * 60
            PomodoroPhase.LONG_BREAK -> settingsData.longBreakMinutes * 60
        }
    }

    fun getTotalRounds(): Int {
        return settingsData.rounds
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}

