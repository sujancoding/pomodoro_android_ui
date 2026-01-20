package com.example.pomodoroapp

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object SettingsKeys {
    val WORK_MINUTES = intPreferencesKey("work_minutes")
    val SHORT_BREAK_MINUTES = intPreferencesKey("short_break_minutes")
    val LONG_BREAK_MINUTES = intPreferencesKey("long_break_minutes")
    val ROUNDS = intPreferencesKey("rounds")

    val DARK_MODE = booleanPreferencesKey("dark_mode")

    val NOTIFICATION_SOUND = stringPreferencesKey("notification_sound")
    val NOTIFICATION_BANNER = booleanPreferencesKey("notification_banner")
    val AUTO_START = booleanPreferencesKey("auto_start")
}