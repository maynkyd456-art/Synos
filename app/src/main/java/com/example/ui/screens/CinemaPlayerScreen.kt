package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Forward10
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Replay10
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Subtitles
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.MovieEntity
import com.example.ui.components.MoviePosterArtwork
import com.example.ui.theme.BebasNeueFamily
import com.example.ui.theme.CinemaEmerald
import com.example.ui.theme.CinemaObsidian
import com.example.ui.theme.CinemaSurfaceHighest
import com.example.ui.theme.StreamCrimson
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.delay

@Composable
fun CinemaPlayerScreen(
    movie: MovieEntity,
    initialSpeed: Float,
    hdrEnabled: Boolean,
    onClose: () -> Unit
) {
    BackHandler { onClose() }

    var isPlaying by remember { mutableStateOf(true) }
    var isLocked by remember { mutableStateOf(false) }
    val totalSeconds = movie.durationMinutes * 60
    var currentSecond by remember(movie.id) { mutableIntStateOf(42) }
    var speed by remember(movie.id) { mutableFloatStateOf(initialSpeed) }
    var subtitleIndex by remember { mutableIntStateOf(0) }
    val subtitleTracks = listOf("English [CC]", "Hindi", "Off")

    LaunchedEffect(isPlaying, speed, movie.id) {
        while (isPlaying && currentSecond < totalSeconds) {
            delay((1000L / speed).toLong().coerceAtLeast(250L))
            currentSecond = (currentSecond + 1).coerceAtMost(totalSeconds)
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "cinema_glow")
    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.25f,
        targetValue = 0.55f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .safeDrawingPadding()
    ) {
        // Atmospheric Cinema Backdrop
        MoviePosterArtwork(
            movie = movie,
            modifier = Modifier
                .fillMaxSize()
                .alpha(if (isPlaying) 0.55f else 0.35f),
            showOverlayTitle = false,
            showBadges = false
        )

        Canvas(modifier = Modifier.fillMaxSize()) {
            val accent = Color(movie.accentHex)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(accent.copy(alpha = pulse), Color.Transparent),
                    center = Offset(size.width * 0.5f, size.height * 0.45f),
                    radius = size.width * 0.7f
                ),
                radius = size.width * 0.7f,
                center = Offset(size.width * 0.5f, size.height * 0.45f)
            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.Black.copy(alpha = 0.75f),
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.88f)
                        )
                    )
                )
        )

        // Top Bar
        if (!isLocked) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .align(Alignment.TopCenter),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = onClose,
                        modifier = Modifier.testTag("player_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                    Column {
                        Text(
                            text = movie.title,
                            fontFamily = BebasNeueFamily,
                            fontSize = 24.sp,
                            color = Color.White
                        )
                        Text(
                            text = buildString {
                                append(if (hdrEnabled) "DOLBY VISION • ATMOS" else "HD 1080P")
                                if (movie.downloadState == MovieEntity.DOWNLOAD_COMPLETED) {
                                    append(" • OFFLINE PLAYBACK")
                                }
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = CinemaEmerald
                        )
                    }
                }

                IconButton(onClick = { isLocked = true }) {
                    Icon(
                        imageVector = Icons.Filled.LockOpen,
                        contentDescription = "Lock controls",
                        tint = Color.White
                    )
                }
            }
        } else {
            Surface(
                onClick = { isLocked = false },
                color = Color.Black.copy(alpha = 0.75f),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 32.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Lock,
                        contentDescription = "Unlock screen",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Text("Screen Locked • Tap to Unlock", color = Color.White)
                }
            }
        }

        // Center Transport Controls
        if (!isLocked) {
            Row(
                modifier = Modifier.align(Alignment.Center),
                horizontalArrangement = Arrangement.spacedBy(28.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { currentSecond = (currentSecond - 10).coerceAtLeast(0) },
                    modifier = Modifier.size(52.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Replay10,
                        contentDescription = "Rewind 10 seconds",
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }

                Surface(
                    onClick = { isPlaying = !isPlaying },
                    color = StreamCrimson,
                    shape = CircleShape,
                    modifier = Modifier
                        .size(72.dp)
                        .testTag("player_play_pause_button")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = if (isPlaying) "Pause" else "Play",
                            tint = Color.White,
                            modifier = Modifier.size(40.dp)
                        )
                    }
                }

                IconButton(
                    onClick = { currentSecond = (currentSecond + 10).coerceAtMost(totalSeconds) },
                    modifier = Modifier.size(52.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Forward10,
                        contentDescription = "Forward 10 seconds",
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }

            // Bottom Scrub & Track Controls
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp)
            ) {
                if (subtitleTracks[subtitleIndex] != "Off") {
                    Surface(
                        color = Color.Black.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Text(
                            text = "[ ${movie.title} — ${subtitleTracks[subtitleIndex]} Subtitles Active ]",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = formatDuration(currentSecond),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White
                    )
                    Slider(
                        value = currentSecond.toFloat(),
                        onValueChange = { currentSecond = it.toInt() },
                        valueRange = 0f..totalSeconds.toFloat(),
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 8.dp),
                        colors = SliderDefaults.colors(
                            thumbColor = StreamCrimson,
                            activeTrackColor = StreamCrimson,
                            inactiveTrackColor = CinemaSurfaceHighest
                        )
                    )
                    Text(
                        text = formatDuration(totalSeconds),
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    TextButton(
                        onClick = {
                            speed = when (speed) {
                                1.0f -> 1.25f
                                1.25f -> 1.5f
                                1.5f -> 0.75f
                                else -> 1.0f
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Speed,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "Speed ${speed}x", color = Color.White)
                    }

                    TextButton(
                        onClick = { subtitleIndex = (subtitleIndex + 1) % subtitleTracks.size }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Subtitles,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = subtitleTracks[subtitleIndex], color = Color.White)
                    }
                }
            }
        }
    }
}

private fun formatDuration(totalSeconds: Int): String {
    val hrs = totalSeconds / 3600
    val mins = (totalSeconds % 3600) / 60
    val secs = totalSeconds % 60
    return if (hrs > 0) {
        String.format("%d:%02d:%02d", hrs, mins, secs)
    } else {
        String.format("%02d:%02d", mins, secs)
    }
}
