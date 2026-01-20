package com.example.pomodoroapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RightSideDrawerContent(
    onClose: () -> Unit,
    onTimerClick: () -> Unit,
    onSettingsClick: () -> Unit,
    isDarkMode: Boolean,
    onThemeToggle: () -> Unit,
    isTimerRunning: Boolean
) {
    ModalDrawerSheet(
        modifier = Modifier
            .fillMaxHeight()
            .width(280.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            IconButton(
                onClick = onClose,
                modifier = Modifier.align(Alignment.TopEnd)
            ) {
                Text("✕")
            }
        }

        Spacer(modifier = Modifier.height(60.dp))

        DrawerItem(title = "Timer", onClick = onTimerClick)
        Spacer(modifier = Modifier.height(12.dp))

        DrawerItem(title = "Settings", onClick = onSettingsClick, enabled = !isTimerRunning)
        Spacer(modifier = Modifier.height(12.dp))

        DrawerItem(
            title = if (isDarkMode) "Dark mode" else "Light mode",
            onClick = onThemeToggle
        )
    }
}

@Composable
private fun DrawerItem(
    title: String,
    onClick: () -> Unit,
    enabled: Boolean = true
) {
    TextButton(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 6.dp)
    ) {
        Text(title)
    }
}