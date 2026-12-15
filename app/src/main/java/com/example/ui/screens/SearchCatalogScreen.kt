package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.MovieEntity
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
fun SearchCatalogScreen(
    query: String,
    yearFilter: String,
    selectedGenre: String,
    results: List<MovieEntity>,
    totalCount: Int,
    onQueryChange: (String) -> Unit,
    onYearFilterChange: (String) -> Unit,
    onGenreChange: (String) -> Unit,
    onMovieClick: (MovieEntity) -> Unit,
    onPlayClick: (MovieEntity) -> Unit,
    onDownloadClick: (MovieEntity) -> Unit
) {
    val yearFilters = listOf("All", "2026", "Waiting Dec 31", "2025 & Older")
    val genres = listOf("All", "Action", "Sci-Fi", "Kaiju", "Adventure", "Epic", "Thriller", "Animation", "Horror", "Drama")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CinemaObsidian)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "EXPLORE CATALOG",
                    fontFamily = BebasNeueFamily,
                    fontSize = 28.sp,
                    color = TextPrimary,
                    letterSpacing = 1.sp
                )
                Surface(
                    color = StreamCrimson.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "${results.size} / $totalCount",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = StreamCrimson,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("search_input_field"),
                placeholder = {
                    Text("Search Avengers, Godzilla, Jumanji, Bharat, genres...")
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = null,
                        tint = TextSecondary
                    )
                },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { onQueryChange("") }) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Clear search",
                                tint = TextSecondary
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = CinemaSurfaceElevated,
                    unfocusedContainerColor = CinemaSurfaceElevated,
                    focusedBorderColor = StreamCrimson,
                    unfocusedBorderColor = CinemaDivider,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary,
                    focusedPlaceholderColor = TextMuted,
                    unfocusedPlaceholderColor = TextMuted
                )
            )
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(yearFilters) { yf ->
                FilterChip(
                    selected = yearFilter == yf,
                    onClick = { onYearFilterChange(yf) },
                    label = { Text(yf) },
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = CinemaSurfaceElevated,
                        labelColor = TextSecondary,
                        selectedContainerColor = StreamCrimson,
                        selectedLabelColor = Color.White
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = yearFilter == yf,
                        borderColor = CinemaDivider
                    )
                )
            }
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
        ) {
            items(genres) { genre ->
                FilterChip(
                    selected = selectedGenre == genre,
                    onClick = { onGenreChange(genre) },
                    label = { Text(genre) },
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = CinemaSurface,
                        labelColor = TextMuted,
                        selectedContainerColor = Color.White,
                        selectedLabelColor = CinemaObsidian
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selectedGenre == genre,
                        borderColor = CinemaDivider
                    )
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(results, key = { it.id }) { movie ->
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
                                .width(64.dp)
                                .height(92.dp),
                            showOverlayTitle = false
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "#${movie.id.toString().padStart(4, '0')}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = StreamCrimson
                                )
                                Text(
                                    text = if (movie.isComingSoon) "WAITING • DEC 31" else "${movie.releaseYear} • ★ ${movie.rating}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (movie.isComingSoon) CinemaGold else TextSecondary
                                )
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = movie.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${movie.genre} • ${movie.language} • ${movie.durationMinutes}m",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextMuted,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        if (movie.isComingSoon) {
                            IconButton(onClick = { onMovieClick(movie) }) {
                                Icon(
                                    imageVector = Icons.Filled.HourglassTop,
                                    contentDescription = "Waiting until Dec 31",
                                    tint = CinemaGold
                                )
                            }
                        } else {
                            Row {
                                IconButton(onClick = { onDownloadClick(movie) }) {
                                    Icon(
                                        imageVector = if (movie.downloadState == MovieEntity.DOWNLOAD_COMPLETED) {
                                            Icons.Filled.DownloadDone
                                        } else {
                                            Icons.Filled.Download
                                        },
                                        contentDescription = "Download ${movie.title}",
                                        tint = if (movie.downloadState == MovieEntity.DOWNLOAD_COMPLETED) {
                                            CinemaEmerald
                                        } else {
                                            TextSecondary
                                        }
                                    )
                                }
                                IconButton(
                                    onClick = { onPlayClick(movie) },
                                    modifier = Modifier
                                        .size(44.dp)
                                        .background(CinemaSurfaceHighest, RoundedCornerShape(22.dp))
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.PlayArrow,
                                        contentDescription = "Play ${movie.title}",
                                        tint = Color.White
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
