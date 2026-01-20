package com.example.pomodoroapp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SettingsViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = SettingsRepository(app.applicationContext)

    private val _settings = MutableStateFlow(PomodoroSettingsData())
    val settings: StateFlow<PomodoroSettingsData> = _settings

    init {
        viewModelScope.launch {
            repo.settingsFlow.collect { data ->
                _settings.value = data
            }
        }
    }
    fun updateAutoStart(value: Boolean) {
        viewModelScope.launch { repo.updateAutoStart(value) }
    }

    fun updateWorkMinutes(value: Int) {
        viewModelScope.launch { repo.updateWorkMinutes(value) }
    }

    fun updateShortBreakMinutes(value: Int) {
        viewModelScope.launch { repo.updateShortBreakMinutes(value) }
    }

    fun updateLongBreakMinutes(value: Int) {
        viewModelScope.launch { repo.updateLongBreakMinutes(value) }
    }

    fun updateRounds(value: Int) {
        viewModelScope.launch { repo.updateRounds(value) }
    }

    fun updateDarkMode(value: Boolean) {
        viewModelScope.launch { repo.updateDarkMode(value) }
    }

    fun updateNotificationSound(value: String) {
        viewModelScope.launch { repo.updateNotificationSound(value) }
    }

    fun updateNotificationBanner(value: Boolean) {
        viewModelScope.launch { repo.updateNotificationBanner(value) }
    }
}