package com.example.pomodoroapp

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun ProgressRing(
    progress: Float,          // 1.0 -> full, 0.0 -> empty
    size: Dp = 280.dp,
    strokeWidth: Dp = 14.dp
) {
    val animatedProgress = animateFloatAsState(
        targetValue = progress,
        label = "ringProgress"
    ).value

    Canvas(modifier = Modifier.size(size)) {

        val stroke = Stroke(
            width = strokeWidth.toPx(),
            cap = StrokeCap.Round
        )

        // Background ring (light gray)
        drawArc(
            color = androidx.compose.ui.graphics.Color.LightGray,
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            style = stroke,
            topLeft = Offset(strokeWidth.toPx() / 2, strokeWidth.toPx() / 2),
            size = Size(
                width = size.toPx() - strokeWidth.toPx(),
                height = size.toPx() - strokeWidth.toPx()
            )
        )

        // Progress ring (main)
        drawArc(
            color = androidx.compose.ui.graphics.Color(0xFF2E2BFF),
            startAngle = -90f,
            sweepAngle = 360f * animatedProgress,
            useCenter = false,
            style = stroke,
            topLeft = Offset(strokeWidth.toPx() / 2, strokeWidth.toPx() / 2),
            size = Size(
                width = size.toPx() - strokeWidth.toPx(),
                height = size.toPx() - strokeWidth.toPx()
            )
        )
    }
}
