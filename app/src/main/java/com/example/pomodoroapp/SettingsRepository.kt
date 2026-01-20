package com.example.pomodoroapp

import android.content.Context
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SettingsRepository(private val context: Context) {

    val settingsFlow: Flow<PomodoroSettingsData> =
        context.dataStore.data.map { prefs ->

            PomodoroSettingsData(
                workMinutes = prefs[SettingsKeys.WORK_MINUTES] ?: 25,
                shortBreakMinutes = prefs[SettingsKeys.SHORT_BREAK_MINUTES] ?: 5,
                longBreakMinutes = prefs[SettingsKeys.LONG_BREAK_MINUTES] ?: 20,
                rounds = prefs[SettingsKeys.ROUNDS] ?: 4,

                darkMode = prefs[SettingsKeys.DARK_MODE] ?: false,

                notificationSound = prefs[SettingsKeys.NOTIFICATION_SOUND] ?: "Default",
                notificationBanner = prefs[SettingsKeys.NOTIFICATION_BANNER] ?: true,
                autoStart = prefs[SettingsKeys.AUTO_START] ?: false

            )
        }
    suspend fun updateAutoStart(value: Boolean) {
        context.dataStore.edit { it[SettingsKeys.AUTO_START] = value }
    }
    suspend fun updateWorkMinutes(value: Int) {
        context.dataStore.edit { it[SettingsKeys.WORK_MINUTES] = value }
    }

    suspend fun updateShortBreakMinutes(value: Int) {
        context.dataStore.edit { it[SettingsKeys.SHORT_BREAK_MINUTES] = value }
    }

    suspend fun updateLongBreakMinutes(value: Int) {
        context.dataStore.edit { it[SettingsKeys.LONG_BREAK_MINUTES] = value }
    }

    suspend fun updateRounds(value: Int) {
        context.dataStore.edit { it[SettingsKeys.ROUNDS] = value }
    }

    suspend fun updateDarkMode(value: Boolean) {
        context.dataStore.edit { it[SettingsKeys.DARK_MODE] = value }
    }

    suspend fun updateNotificationSound(value: String) {
        context.dataStore.edit { it[SettingsKeys.NOTIFICATION_SOUND] = value }
    }

    suspend fun updateNotificationBanner(value: Boolean) {
        context.dataStore.edit { it[SettingsKeys.NOTIFICATION_BANNER] = value }
    }
}