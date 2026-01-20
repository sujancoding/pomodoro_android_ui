package com.example.pomodoroapp

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.platform.LocalContext


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onOpenMenu: () -> Unit,
    isDarkMode: Boolean,
    onThemeToggle: () -> Unit,
    settingsVm: SettingsViewModel = viewModel()
) {
    val context = LocalContext.current
    val settings by settingsVm.settings.collectAsState()

    val soundOptions = listOf("Default", "Bell", "Chime", "Digital", "Pop")

    var soundExpanded by remember { mutableStateOf(false) }



    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                actions = {
                    IconButton(onClick = onOpenMenu) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            // ✅ Work Duration Slider
            Text("Work Duration: ${settings.workMinutes} min")
            Slider(
                value = settings.workMinutes.toFloat(),
                onValueChange = { settingsVm.updateWorkMinutes(it.toInt()) },
                valueRange = 5f..60f,
                steps = 55
            )

            // ✅ Short Break Slider
            Text("Short Break: ${settings.shortBreakMinutes} min")
            Slider(
                value = settings.shortBreakMinutes.toFloat(),
                onValueChange = { settingsVm.updateShortBreakMinutes(it.toInt()) },
                valueRange = 1f..30f,
                steps = 29
            )

            // ✅ Long Break Slider
            Text("Long Break: ${settings.longBreakMinutes} min")
            Slider(
                value = settings.longBreakMinutes.toFloat(),
                onValueChange = { settingsVm.updateLongBreakMinutes(it.toInt()) },
                valueRange = 1f..45f,
                steps = 44
            )

            // ✅ Rounds Slider
            Text("Rounds: ${settings.rounds}")
            Slider(
                value = settings.rounds.toFloat(),
                onValueChange = { settingsVm.updateRounds(it.toInt()) },
                valueRange = 2f..15f,
                steps = 12
            )

            Divider()

            // ✅ Theme Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Dark Mode")
                Switch(
                    checked = isDarkMode,
                    onCheckedChange = {
                        settingsVm.updateDarkMode(it)
                    }
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Auto Start")
                Switch(
                    checked = settings.autoStart,
                    onCheckedChange = { settingsVm.updateAutoStart(it) }
                )
            }


            // ✅ Notification Banner
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Notification Banner")
                Switch(
                    checked = settings.notificationBanner,
                    onCheckedChange = { settingsVm.updateNotificationBanner(it) }
                )
            }

            // ✅ Notification Sound Dropdown
            Text("Notification Sound")
            ExposedDropdownMenuBox(
                expanded = soundExpanded,
                onExpandedChange = { soundExpanded = !soundExpanded }
            ) {
                OutlinedTextField(
                    value = settings.notificationSound,
                    onValueChange = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    readOnly = true,
                    label = { Text("Select Sound") }
                )

                ExposedDropdownMenu(
                    expanded = soundExpanded,
                    onDismissRequest = { soundExpanded = false }
                ) {
                    soundOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                settingsVm.updateNotificationSound(option)

                                // ✅ Play preview sound immediately
                                SoundPlayer.playSound(context, option)

                                soundExpanded = false
                            }
                        )
                    }
                }
            }
        }
    }
}
