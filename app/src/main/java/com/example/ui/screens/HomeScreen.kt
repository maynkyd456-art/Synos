package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.MovieEntity
import com.example.ui.CountdownState
import com.example.ui.HomeFeedState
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
fun HomeScreen(
    feed: HomeFeedState,
    selectedCity: String,
    countdown: CountdownState,
    onMovieClick: (MovieEntity) -> Unit,
    onPlayClick: (MovieEntity) -> Unit,
    onDownloadClick: (MovieEntity) -> Unit,
    onToggleMyList: (MovieEntity) -> Unit,
    onToggleNotify: (MovieEntity) -> Unit,
    onSelectGenre: (String) -> Unit,
    onOpenSearch: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenWaitingTab: () -> Unit,
    onReplayIntro: () -> Unit
) {
    if (feed.isLoading) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(CinemaObsidian),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator(color = StreamCrimson)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Loading 1,000+ Movies on Stream Plus...",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
        }
        return
    }

    val genres = listOf(
        "All", "Action", "Sci-Fi", "Kaiju", "Adventure", "Epic", "Thriller", "Animation", "Horror", "Drama"
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CinemaObsidian),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // Top Brand Header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onReplayIntro() }
                        .padding(vertical = 4.dp, horizontal = 2.dp)
                ) {
                    Text(
                        text = "STREAM",
                        fontFamily = BebasNeueFamily,
                        fontSize = 28.sp,
                        color = StreamCrimson,
                        letterSpacing = 1.5.sp
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "PLUS",
                        fontFamily = BebasNeueFamily,
                        fontSize = 28.sp,
                        color = Color.White,
                        letterSpacing = 1.5.sp
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        onClick = onOpenSettings,
                        color = CinemaSurfaceElevated,
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(1.dp, CinemaDivider),
                        modifier = Modifier.testTag("home_city_chip")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocationOn,
                                contentDescription = "City",
                                tint = StreamCrimson,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = selectedCity,
                                style = MaterialTheme.typography.labelMedium,
                                color = TextPrimary
                            )
                        }
                    }

                    IconButton(
                        onClick = onOpenSearch,
                        modifier = Modifier.testTag("home_search_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Search 1000 movies",
                            tint = TextPrimary
                        )
                    }

                    IconButton(
                        onClick = onOpenSettings,
                        modifier = Modifier.testTag("home_settings_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Settings,
                            contentDescription = "Settings",
                            tint = TextPrimary
                        )
                    }
                }
            }
        }

        // Catalog Badge + Genre Filter Strip
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                item {
                    Surface(
                        onClick = onOpenSearch,
                        color = StreamCrimson.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, StreamCrimson.copy(alpha = 0.55f))
                    ) {
                        Text(
                            text = "${feed.totalCatalogCount} MOVIES",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = StreamCrimson,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
                items(genres) { genre ->
                    FilterChip(
                        selected = feed.selectedGenreFilter == genre,
                        onClick = { onSelectGenre(genre) },
                        label = { Text(genre) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = CinemaSurfaceElevated,
                            labelColor = TextSecondary,
                            selectedContainerColor = Color.White,
                            selectedLabelColor = CinemaObsidian
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = feed.selectedGenreFilter == genre,
                            borderColor = CinemaDivider
                        )
                    )
                }
            }
        }

        // Featured Hero Pager (Avengers: Doomsday, Godzilla Minus Zero, etc.)
        if (feed.heroMovies.isNotEmpty()) {
            item {
                val pagerState = rememberPagerState(pageCount = { feed.heroMovies.size })
                Column(modifier = Modifier.fillMaxWidth()) {
                    HorizontalPager(
                        state = pagerState,
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        pageSpacing = 12.dp
                    ) { page ->
                        val movie = feed.heroMovies[page]
                        HeroFeatureCard(
                            movie = movie,
                            onCardClick = { onMovieClick(movie) },
                            onPlayClick = { onPlayClick(movie) },
                            onDownloadClick = { onDownloadClick(movie) },
                            onToggleMyList = { onToggleMyList(movie) },
                            onToggleNotify = { onToggleNotify(movie) }
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(feed.heroMovies.size) { index ->
                            val active = pagerState.currentPage == index
                            Box(
                                modifier = Modifier
                                    .padding(horizontal = 3.dp)
                                    .width(if (active) 18.dp else 6.dp)
                                    .height(6.dp)
                                    .clip(CircleShape)
                                    .background(if (active) StreamCrimson else CinemaDivider)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(18.dp))
            }
        }

        // Waiting List Banner Shelf (Jumanji: Open World, Bharat, Samudra - Dec 31)
        if (feed.waitingDec31Movies.isNotEmpty()) {
            item {
                WaitingBannerSection(
                    waitingMovies = feed.waitingDec31Movies,
                    countdown = countdown,
                    onMovieClick = onMovieClick,
                    onToggleNotify = onToggleNotify,
                    onSeeAll = onOpenWaitingTab
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        // 2026 New Blockbusters Shelf
        if (feed.new2026Releases.isNotEmpty()) {
            item {
                MovieShelf(
                    title = "2026 New Releases",
                    subtitle = "Fresh theatrical & streaming drops",
                    movies = feed.new2026Releases,
                    onMovieClick = onMovieClick
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        // Top 10 in Selected City
        if (feed.topTenInCity.isNotEmpty()) {
            item {
                TopTenCityShelf(
                    city = selectedCity,
                    movies = feed.topTenInCity,
                    onMovieClick = onMovieClick
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        // My List
        if (feed.myList.isNotEmpty()) {
            item {
                MovieShelf(
                    title = "My List",
                    subtitle = "${feed.myList.size} saved titles",
                    movies = feed.myList,
                    onMovieClick = onMovieClick
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        // Trending Now
        if (feed.trendingNow.isNotEmpty()) {
            item {
                MovieShelf(
                    title = "Trending Now",
                    subtitle = "Most watched this week",
                    movies = feed.trendingNow,
                    onMovieClick = onMovieClick
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        // Action, Sci-Fi & Kaiju
        if (feed.actionSciFi.isNotEmpty()) {
            item {
                MovieShelf(
                    title = "Action, Sci-Fi & Kaiju",
                    subtitle = "High-octane blockbusters",
                    movies = feed.actionSciFi,
                    onMovieClick = onMovieClick
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        // Epic, Drama & Adventure
        if (feed.epicDrama.isNotEmpty()) {
            item {
                MovieShelf(
                    title = "Epic, Drama & Adventure",
                    subtitle = "Grand cinema & thrillers",
                    movies = feed.epicDrama,
                    onMovieClick = onMovieClick
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        // Anime, Animation & Horror
        if (feed.animeAndAnimation.isNotEmpty()) {
            item {
                MovieShelf(
                    title = "Animation, Fantasy & Horror",
                    subtitle = "Explore all ${feed.totalCatalogCount} titles in Search",
                    movies = feed.animeAndAnimation,
                    onMovieClick = onMovieClick
                )
            }
        }
    }
}

@Composable
private fun HeroFeatureCard(
    movie: MovieEntity,
    onCardClick: () -> Unit,
    onPlayClick: () -> Unit,
    onDownloadClick: () -> Unit,
    onToggleMyList: () -> Unit,
    onToggleNotify: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(430.dp)
            .clip(RoundedCornerShape(18.dp))
            .border(1.dp, CinemaDivider, RoundedCornerShape(18.dp))
            .clickable { onCardClick() }
    ) {
        MoviePosterArtwork(
            movie = movie,
            modifier = Modifier.fillMaxSize(),
            showOverlayTitle = false,
            showBadges = false
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.25f),
                            Color.Transparent,
                            CinemaObsidian.copy(alpha = 0.85f),
                            CinemaObsidian
                        )
                    )
                )
        )

        // Top tag
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = if (movie.isComingSoon) CinemaGold else StreamCrimson,
                shape = RoundedCornerShape(6.dp)
            ) {
                Text(
                    text = if (movie.isComingSoon) "WAITING • DEC 31" else "${movie.releaseYear} BLOCKBUSTER",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = if (movie.isComingSoon) CinemaObsidian else Color.White,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
            Surface(
                color = Color.Black.copy(alpha = 0.65f),
                shape = RoundedCornerShape(6.dp)
            ) {
                Text(
                    text = "★ ${movie.rating}  •  ${movie.maturityRating}",
                    style = MaterialTheme.typography.labelSmall,
                    color = CinemaGold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }

        // Bottom info + actions
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = movie.title,
                fontFamily = BebasNeueFamily,
                fontSize = 38.sp,
                lineHeight = 40.sp,
                color = Color.White,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${movie.genre}  •  ${movie.language}  •  ${movie.qualityTag}",
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // My List / Info
                OutlinedButton(
                    onClick = onToggleMyList,
                    modifier = Modifier.height(46.dp),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                    contentPadding = PaddingValues(horizontal = 12.dp)
                ) {
                    Icon(
                        imageVector = if (movie.isInMyList) Icons.Filled.Check else Icons.Filled.Add,
                        contentDescription = "My List",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }

                if (movie.isComingSoon) {
                    Button(
                        onClick = onToggleNotify,
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (movie.isNotifyEnabled) CinemaEmerald else CinemaGold,
                            contentColor = CinemaObsidian
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(
                            imageVector = if (movie.isNotifyEnabled) Icons.Filled.NotificationsActive else Icons.Filled.NotificationsNone,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (movie.isNotifyEnabled) "Waiting • Dec 31" else "Notify Me",
                            fontWeight = FontWeight.Bold
                        )
                    }
                } else {
                    Button(
                        onClick = onPlayClick,
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("hero_play_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = CinemaObsidian
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "Play", fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = onDownloadClick,
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("hero_download_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CinemaSurfaceHighest,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(
                            imageVector = when (movie.downloadState) {
                                MovieEntity.DOWNLOAD_COMPLETED -> Icons.Filled.DownloadDone
                                else -> Icons.Filled.Download
                            },
                            contentDescription = null,
                            tint = if (movie.downloadState == MovieEntity.DOWNLOAD_COMPLETED) CinemaEmerald else Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = when (movie.downloadState) {
                                MovieEntity.DOWNLOAD_ACTIVE -> "${movie.downloadProgress}%"
                                MovieEntity.DOWNLOAD_COMPLETED -> "Saved"
                                else -> "Download"
                            },
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                OutlinedButton(
                    onClick = onCardClick,
                    modifier = Modifier.height(46.dp),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                    contentPadding = PaddingValues(horizontal = 12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = "Details",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun WaitingBannerSection(
    waitingMovies: List<MovieEntity>,
    countdown: CountdownState,
    onMovieClick: (MovieEntity) -> Unit,
    onToggleNotify: (MovieEntity) -> Unit,
    onSeeAll: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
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
                        text = "Waiting • Releasing Dec 31",
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary
                    )
                }
                Text(
                    text = "${countdown.days}d ${countdown.hours}h ${countdown.minutes}m ${countdown.seconds}s left",
                    style = MaterialTheme.typography.labelMedium,
                    color = CinemaGold
                )
            }
            Surface(
                onClick = onSeeAll,
                color = CinemaSurfaceElevated,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "See All",
                    style = MaterialTheme.typography.labelLarge,
                    color = TextPrimary,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(waitingMovies, key = { it.id }) { movie ->
                Surface(
                    onClick = { onMovieClick(movie) },
                    color = CinemaSurface,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, CinemaGold.copy(alpha = 0.35f)),
                    modifier = Modifier.width(265.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        MoviePosterArtwork(
                            movie = movie,
                            modifier = Modifier
                                .width(78.dp)
                                .height(112.dp),
                            showOverlayTitle = false
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "COMING DEC 31",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = CinemaGold
                            )
                            Text(
                                text = movie.title,
                                fontFamily = BebasNeueFamily,
                                fontSize = 22.sp,
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${movie.genre} • ${movie.language}",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMuted,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Surface(
                                onClick = { onToggleNotify(movie) },
                                color = if (movie.isNotifyEnabled) CinemaEmerald.copy(alpha = 0.2f) else CinemaSurfaceHighest,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = if (movie.isNotifyEnabled) Icons.Filled.NotificationsActive else Icons.Filled.NotificationsNone,
                                        contentDescription = null,
                                        tint = if (movie.isNotifyEnabled) CinemaEmerald else TextPrimary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = if (movie.isNotifyEnabled) "Notifying" else "Remind Me",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (movie.isNotifyEnabled) CinemaEmerald else TextPrimary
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

@Composable
private fun TopTenCityShelf(
    city: String,
    movies: List<MovieEntity>,
    onMovieClick: (MovieEntity) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Text(
                text = "Top 10 in $city Today",
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary
            )
            Text(
                text = "Change city anytime in Settings",
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(movies.size) { index ->
                val movie = movies[index]
                val rank = index + 1
                Box(
                    modifier = Modifier
                        .width(152.dp)
                        .height(180.dp)
                        .clickable { onMovieClick(movie) }
                ) {
                    MoviePosterArtwork(
                        movie = movie,
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .width(118.dp)
                            .height(174.dp)
                    )
                    Text(
                        text = "$rank",
                        fontFamily = BebasNeueFamily,
                        fontSize = 84.sp,
                        color = Color.White,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .offset(x = (-2).dp, y = 12.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun MovieShelf(
    title: String,
    subtitle: String,
    movies: List<MovieEntity>,
    onMovieClick: (MovieEntity) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(movies, key = { it.id }) { movie ->
                MoviePosterArtwork(
                    movie = movie,
                    modifier = Modifier
                        .width(122.dp)
                        .height(180.dp)
                        .clickable { onMovieClick(movie) }
                )
            }
        }
    }
}
