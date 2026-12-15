package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BebasNeueFamily
import com.example.ui.theme.CinemaObsidian
import com.example.ui.theme.StreamCrimson
import com.example.ui.theme.StreamCrimsonBright
import com.example.ui.theme.StreamCrimsonDeep
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Netflix-inspired dark cinema intro displaying ONLY the user's app name: "STREAM PLUS".
 * Features kinetic crimson vertical light ribbons, audio-pulse bar sweep, and dramatic wordmark zoom.
 */
@Composable
fun StreamPlusIntroScreen(
    onIntroFinished: () -> Unit
) {
    val emblemScale = remember { Animatable(0.75f) }
    val emblemAlpha = remember { Animatable(0f) }
    val ribbonSweep = remember { Animatable(0f) }
    val titleAlpha = remember { Animatable(0f) }
    val titleScale = remember { Animatable(0.92f) }
    val screenFade = remember { Animatable(1f) }

    LaunchedEffect(Unit) {
        launch {
            emblemAlpha.animateTo(1f, animationSpec = tween(420, easing = FastOutSlowInEasing))
        }
        launch {
            emblemScale.animateTo(1.12f, animationSpec = tween(950, easing = FastOutSlowInEasing))
        }
        delay(280)
        launch {
            ribbonSweep.animateTo(1f, animationSpec = tween(1200, easing = LinearEasing))
        }
        delay(340)
        launch {
            titleAlpha.animateTo(1f, animationSpec = tween(550, easing = FastOutSlowInEasing))
        }
        launch {
            titleScale.animateTo(1.06f, animationSpec = tween(1450, easing = FastOutSlowInEasing))
        }
        delay(1750)
        screenFade.animateTo(0f, animationSpec = tween(380))
        onIntroFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CinemaObsidian)
            .alpha(screenFade.value)
            .safeDrawingPadding()
    ) {
        // Netflix-style vertical crimson light ribbon spectrum sweep
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val sweepProgress = ribbonSweep.value

            // Radial crimson cinema glow behind the brand
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        StreamCrimson.copy(alpha = 0.28f * emblemAlpha.value),
                        Color.Transparent
                    ),
                    center = Offset(w / 2f, h / 2f),
                    radius = w * 0.72f
                ),
                radius = w * 0.72f,
                center = Offset(w / 2f, h / 2f)
            )

            // Animated vertical spectral ribbons mimicking the iconic streaming intro prism
            if (sweepProgress > 0.01f) {
                val barCount = 19
                val barWidth = w / barCount
                for (i in 0 until barCount) {
                    val distFromCenter = kotlin.math.abs(i - barCount / 2f) / (barCount / 2f)
                    val localProgress = ((sweepProgress - distFromCenter * 0.35f) / 0.65f).coerceIn(0f, 1f)
                    if (localProgress > 0f) {
                        val barAlpha = (1f - distFromCenter * 0.55f) * 0.36f * (1f - (sweepProgress - 0.7f).coerceAtLeast(0f) / 0.3f)
                        val barColor = when {
                            i % 4 == 0 -> StreamCrimsonBright
                            i % 3 == 0 -> Color(0xFFFF6B35)
                            i % 2 == 0 -> StreamCrimson
                            else -> StreamCrimsonDeep
                        }
                        val heightFactor = 0.25f + 0.75f * localProgress
                        val topY = (h - h * heightFactor) / 2f
                        drawRoundRect(
                            color = barColor.copy(alpha = barAlpha.coerceIn(0f, 0.5f)),
                            topLeft = Offset(i * barWidth + 2f, topY),
                            size = Size(barWidth - 4f, h * heightFactor),
                            cornerRadius = CornerRadius(4f, 4f)
                        )
                    }
                }
            }
        }

        // Center kinetic emblem + STREAM PLUS title
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .scale(titleScale.value),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Bold S+ Monogram Emblem
            Row(
                modifier = Modifier
                    .scale(emblemScale.value)
                    .alpha(emblemAlpha.value),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(12.dp)
                        .height(54.dp)
                        .background(
                            Brush.verticalGradient(
                                listOf(StreamCrimsonBright, StreamCrimsonDeep)
                            )
                        )
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "S+",
                    fontFamily = BebasNeueFamily,
                    fontSize = 68.sp,
                    color = StreamCrimson,
                    letterSpacing = 3.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // App Name Only: STREAM PLUS
            Row(
                modifier = Modifier.alpha(titleAlpha.value),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "STREAM",
                    fontFamily = BebasNeueFamily,
                    fontSize = 48.sp,
                    letterSpacing = 6.sp,
                    color = StreamCrimson
                )
                Text(
                    text = "PLUS",
                    fontFamily = BebasNeueFamily,
                    fontSize = 48.sp,
                    letterSpacing = 6.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "1,000+ CINEMA ORIGINALS",
                style = MaterialTheme.typography.labelMedium.copy(
                    letterSpacing = 3.5.sp,
                    fontWeight = FontWeight.Medium
                ),
                color = Color.White.copy(alpha = 0.65f * titleAlpha.value)
            )
        }

        // Skip Intro affordance
        TextButton(
            onClick = onIntroFinished,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .testTag("skip_intro_button")
        ) {
            Text(
                text = "Skip Intro",
                style = MaterialTheme.typography.labelLarge,
                color = Color.White.copy(alpha = 0.7f)
            )
        }
    }
}
