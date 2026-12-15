package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.LockClock
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.MovieEntity
import com.example.ui.CountdownState
import com.example.ui.components.MoviePosterArtwork
import com.example.ui.theme.BebasNeueFamily
import com.example.ui.theme.CinemaDivider
import com.example.ui.theme.CinemaEmerald
import com.example.ui.theme.CinemaGold
import com.example.ui.theme.CinemaObsidian
import com.example.ui.theme.CinemaSurface
import com.example.ui.theme.CinemaSurfaceElevated
import com.example.ui.theme.CinemaSurfaceHighest
import com.example.ui.theme.StreamCrimson
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun WaitingListScreen(
    waitingMovies: List<MovieEntity>,
    countdown: CountdownState,
    onMovieClick: (MovieEntity) -> Unit,
    onToggleNotify: (MovieEntity) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CinemaObsidian),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "COMING SOON • WAITING QUEUE",
                fontFamily = BebasNeueFamily,
                fontSize = 30.sp,
                color = TextPrimary,
                letterSpacing = 1.sp
            )
            Text(
                text = "Upcoming releases locked until December 31, 2026",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Live Countdown Hero Card
            Surface(
                color = CinemaSurface,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, CinemaGold.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    StreamCrimson.copy(alpha = 0.22f),
                                    CinemaGold.copy(alpha = 0.14f),
                                    CinemaSurface
                                )
                            )
                        )
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.HourglassTop,
                            contentDescription = null,
                            tint = CinemaGold,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "WORLDWIDE DROP • 31 DECEMBER 2026",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = CinemaGold
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        CountdownDigitBox("${countdown.days}", "DAYS")
                        CountdownDigitBox("${countdown.hours}".padStart(2, '0'), "HRS")
                        CountdownDigitBox("${countdown.minutes}".padStart(2, '0'), "MIN")
                        CountdownDigitBox("${countdown.seconds}".padStart(2, '0'), "SEC")
                    }
                }
            }
        }

        items(waitingMovies, key = { it.id }) { movie ->
            Surface(
                color = CinemaSurface,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, CinemaDivider),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onMovieClick(movie) }
                    .testTag("waiting_movie_card_${movie.id}")
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                    ) {
                        MoviePosterArtwork(
                            movie = movie,
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                            showOverlayTitle = false
                        )
                        Surface(
                            color = Color.Black.copy(alpha = 0.78f),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.LockClock,
                                    contentDescription = null,
                                    tint = CinemaGold,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = movie.releaseDateLabel.uppercase(),
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = CinemaGold
                                )
                            }
                        }
                    }

                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = movie.title,
                            fontFamily = BebasNeueFamily,
                            fontSize = 30.sp,
                            color = TextPrimary
                        )
                        Text(
                            text = "${movie.genre}  •  ${movie.language}  •  ${movie.qualityTag}",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextMuted
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = movie.synopsis,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Starring: ${movie.castList}",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted
                        )
                        Spacer(modifier = Modifier.height(14.dp))

                        Button(
                            onClick = { onToggleNotify(movie) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (movie.isNotifyEnabled) CinemaEmerald else CinemaGold,
                                contentColor = CinemaObsidian
                            ),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(
                                imageVector = if (movie.isNotifyEnabled) Icons.Filled.NotificationsActive else Icons.Filled.NotificationsNone,
                                contentDescription = null
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (movie.isNotifyEnabled) {
                                    "Waiting Reminder Set • Dec 31"
                                } else {
                                    "Notify Me When Released"
                                },
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CountdownDigitBox(value: String, unit: String) {
    Surface(
        color = CinemaSurfaceHighest,
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.width(68.dp)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontFamily = BebasNeueFamily,
                fontSize = 28.sp,
                color = Color.White
            )
            Text(
                text = unit,
                style = MaterialTheme.typography.labelSmall,
                color = CinemaGold
            )
        }
    }
}
