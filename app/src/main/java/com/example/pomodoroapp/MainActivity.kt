package com.example.pomodoroapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.pomodoroapp.ui.theme.PomodoroAppTheme

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
import androidx.lifecycle.viewmodel.compose.viewModel
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat

import androidx.compose.runtime.collectAsState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val requestPermissionLauncher =
            registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
                // nothing needed now
            }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val permission = Manifest.permission.POST_NOTIFICATIONS

            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(permission)
            }
        }
        setContent {

            val settingsVm: SettingsViewModel = viewModel()
            val settings by settingsVm.settings.collectAsState()

            val pomodoroVm: PomodoroViewModel = viewModel()
            val pomodoroState by pomodoroVm.uiState.collectAsState()

            PomodoroAppTheme(darkTheme = settings.darkMode) {

                val navController = rememberNavController()
                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val scope = rememberCoroutineScope()

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        RightSideDrawerContent(
                            onClose = { scope.launch { drawerState.close() } },
                            onTimerClick = {
                                navController.navigate(Routes.Timer.route) { popUpTo(0) }
                                scope.launch { drawerState.close() }
                            },
                            onSettingsClick = {
                                navController.navigate(Routes.Settings.route) { popUpTo(0) }
                                scope.launch { drawerState.close() }
                            },
                            isDarkMode = settings.darkMode,
                            onThemeToggle = {
                                settingsVm.updateDarkMode(!settings.darkMode)
                            },
                            isTimerRunning = pomodoroState.isRunning
                        )
                    },
                    gesturesEnabled = true
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = Routes.Timer.route
                    ) {
                        composable(Routes.Timer.route) {
                            TimerScreen(
                                onOpenMenu = { scope.launch { drawerState.open() } },
                                vm = pomodoroVm
                            )
                        }
                        composable(Routes.Settings.route) {
                            SettingsScreen(
                                onOpenMenu = { scope.launch { drawerState.open() } },
                                isDarkMode = settings.darkMode,
                                onThemeToggle = {
                                    settingsVm.updateDarkMode(!settings.darkMode)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

