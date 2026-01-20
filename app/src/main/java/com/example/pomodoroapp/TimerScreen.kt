package com.example.pomodoroapp

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.collectLatest
import androidx.compose.animation.core.animateFloatAsState
import android.content.Intent
import androidx.compose.ui.platform.LocalContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimerScreen(
    onOpenMenu: () -> Unit,
    vm: PomodoroViewModel
) {
    val state by vm.uiState.collectAsState()
    val rawProgress = state.remainingSeconds.toFloat() / state.totalSeconds.toFloat()
    val context = LocalContext.current

    val animatedProgress by animateFloatAsState(
        targetValue = rawProgress,
        label = "progress"
    )
    val minutes = state.remainingSeconds / 60
    val seconds = state.remainingSeconds % 60
    val timeText = "%02d:%02d".format(minutes, seconds)

    val phaseText = when (state.phase) {
        PomodoroPhase.FOCUS -> "FOCUS"
        PomodoroPhase.SHORT_BREAK -> "BREAK"
        PomodoroPhase.LONG_BREAK -> "LONG BREAK"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "pomodoro",
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(onClick = onOpenMenu) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.Center
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Box(
                    modifier = Modifier.size(280.dp),
                    contentAlignment = Alignment.Center
                ) {
                    ProgressRing(progress = rawProgress)

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = timeText,
                            fontSize = 52.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = phaseText,
                            fontSize = 16.sp,
                            letterSpacing = 2.sp
                        )
                    }

            }

                Spacer(modifier = Modifier.height(30.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(24.dp)
                ) {

                    // ✅ Reset
                    IconButton(onClick = { vm.reset() }) {
                        Icon(Icons.Filled.Refresh, contentDescription = "Reset")
                    }

                    // ✅ Play / Pause
                    Button(
                        onClick = {
                            if (state.isRunning) vm.pause() else vm.start()
                        },
                        modifier = Modifier.size(64.dp),
                        shape = CircleShape,
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Icon(
                            imageVector = if (state.isRunning) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = "Play Pause"
                        )
                    }

                    // ✅ Skip
                    IconButton(onClick = { vm.skip() }) {
                        Icon(Icons.Filled.SkipNext, contentDescription = "Skip")
                    }
                }


                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "${state.currentRound} of ${vm.getTotalRounds()}\nsessions",
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(120.dp))

                Text(
                    text = "Made with love by ZysiTech",
                    fontSize = 14.sp
                )
            }
        }
    }
}
