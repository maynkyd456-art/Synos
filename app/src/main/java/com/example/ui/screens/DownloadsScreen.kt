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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.MovieEntity
import com.example.data.settings.StreamPlusSettings
import com.example.ui.components.MoviePosterArtwork
import com.example.ui.theme.BebasNeueFamily
import com.example.ui.theme.CinemaDivider
import com.example.ui.theme.CinemaEmerald
import com.example.ui.theme.CinemaObsidian
import com.example.ui.theme.CinemaSurface
import com.example.ui.theme.CinemaSurfaceElevated
import com.example.ui.theme.CinemaSurfaceHighest
import com.example.ui.theme.StreamCrimson
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun DownloadsScreen(
    downloads: List<MovieEntity>,
    suggestedMovies: List<MovieEntity>,
    settings: StreamPlusSettings,
    onMovieClick: (MovieEntity) -> Unit,
    onPlayClick: (MovieEntity) -> Unit,
    onDownloadAction: (MovieEntity) -> Unit,
    onDeleteDownload: (MovieEntity) -> Unit,
    onOpenDownloadSettings: () -> Unit
) {
    val totalMbUsed = downloads
        .filter { it.downloadState == MovieEntity.DOWNLOAD_COMPLETED }
        .sumOf { it.fileSizeMb }
    val totalGbUsed = totalMbUsed / 1000.0

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CinemaObsidian),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "MY DOWNLOADS",
                    fontFamily = BebasNeueFamily,
                    fontSize = 28.sp,
                    color = TextPrimary,
                    letterSpacing = 1.sp
                )
                IconButton(onClick = onOpenDownloadSettings) {
                    Icon(
                        imageVector = Icons.Filled.Settings,
                        contentDescription = "Download settings",
                        tint = TextPrimary
                    )
                }
            }

            // Smart Downloads & Storage Summary Card
            Surface(
                color = CinemaSurface,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, CinemaDivider),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AutoAwesome,
                                contentDescription = null,
                                tint = CinemaEmerald,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Smart Downloads: ${if (settings.smartDownloads) "ON" else "OFF"}",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                        }
                        Text(
                            text = settings.downloadQuality,
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    LinearProgressIndicator(
                        progress = { (totalGbUsed / 32.0).toFloat().coerceIn(0.02f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = StreamCrimson,
                        trackColor = CinemaSurfaceHighest
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = String.format("%.2f GB used (%d offline)", totalGbUsed, downloads.size),
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                        Text(
                            text = settings.downloadLocation,
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted
                        )
                    }
                }
            }
        }

        if (downloads.isEmpty()) {
            item {
                Surface(
                    color = CinemaSurfaceElevated,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Download,
                            contentDescription = null,
                            tint = StreamCrimson,
                            modifier = Modifier.size(44.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "No Offline Movies Yet",
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Download any 2026 blockbuster below to watch offline in ${settings.downloadQuality}.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                }
            }
        } else {
            items(downloads, key = { it.id }) { movie ->
                Surface(
                    color = CinemaSurface,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, CinemaDivider),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onMovieClick(movie) }
                        .testTag("download_item_${movie.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        MoviePosterArtwork(
                            movie = movie,
                            modifier = Modifier
                                .width(72.dp)
                                .height(102.dp),
                            showOverlayTitle = false
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = movie.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${movie.downloadQuality}  •  ${movie.fileSizeMb} MB",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMuted
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            when (movie.downloadState) {
                                MovieEntity.DOWNLOAD_ACTIVE -> {
                                    Text(
                                        text = "Downloading ${movie.downloadProgress}%...",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = StreamCrimson
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    LinearProgressIndicator(
                                        progress = { movie.downloadProgress / 100f },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(5.dp)
                                            .clip(RoundedCornerShape(3.dp)),
                                        color = StreamCrimson,
                                        trackColor = CinemaSurfaceHighest
                                    )
                                }
                                MovieEntity.DOWNLOAD_PAUSED -> {
                                    Text(
                                        text = "Paused at ${movie.downloadProgress}%",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TextSecondary
                                    )
                                }
                                MovieEntity.DOWNLOAD_COMPLETED -> {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.DownloadDone,
                                            contentDescription = null,
                                            tint = CinemaEmerald,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "Ready to watch offline",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = CinemaEmerald
                                        )
                                    }
                                }
                            }
                        }

                        Row {
                            if (movie.downloadState == MovieEntity.DOWNLOAD_COMPLETED) {
                                IconButton(
                                    onClick = { onPlayClick(movie) },
                                    modifier = Modifier
                                        .size(44.dp)
                                        .background(Color.White, RoundedCornerShape(22.dp))
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.PlayArrow,
                                        contentDescription = "Play offline",
                                        tint = CinemaObsidian
                                    )
                                }
                            } else {
                                IconButton(onClick = { onDownloadAction(movie) }) {
                                    Icon(
                                        imageVector = if (movie.downloadState == MovieEntity.DOWNLOAD_ACTIVE) {
                                            Icons.Filled.Pause
                                        } else {
                                            Icons.Filled.Download
                                        },
                                        contentDescription = "Toggle download",
                                        tint = StreamCrimson
                                    )
                                }
                            }
                            IconButton(onClick = { onDeleteDownload(movie) }) {
                                Icon(
                                    imageVector = Icons.Filled.DeleteOutline,
                                    contentDescription = "Remove download",
                                    tint = TextSecondary
                                )
                            }
                        }
                    }
                }
            }
        }

        // Quick 1-Tap Offline Suggestions
        item {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Available to Download (2026 Hits)",
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary
            )
            Text(
                text = "Tap Download to save for offline viewing",
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted
            )
        }

        items(suggestedMovies.take(8), key = { "sug_${it.id}" }) { movie ->
            Surface(
                color = CinemaSurface,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onMovieClick(movie) }
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MoviePosterArtwork(
                        movie = movie,
                        modifier = Modifier
                            .width(58.dp)
                            .height(84.dp),
                        showOverlayTitle = false
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = movie.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${movie.releaseYear} • ${movie.genre} • ${movie.fileSizeMb} MB",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted
                        )
                    }
                    Button(
                        onClick = { onDownloadAction(movie) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CinemaSurfaceHighest,
                            contentColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Download,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "Get", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}
