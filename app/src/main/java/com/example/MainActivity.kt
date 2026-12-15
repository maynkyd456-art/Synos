package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.HourglassTop
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.MovieEntity
import com.example.ui.MainTab
import com.example.ui.StreamPlusViewModel
import com.example.ui.components.MovieDetailSheet
import com.example.ui.screens.CinemaPlayerScreen
import com.example.ui.screens.DownloadsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SearchCatalogScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.StreamPlusIntroScreen
import com.example.ui.screens.WaitingListScreen
import com.example.ui.theme.CinemaObsidian
import com.example.ui.theme.CinemaSurface
import com.example.ui.theme.CinemaSurfaceHighest
import com.example.ui.theme.StreamCrimson
import com.example.ui.theme.StreamPlusTheme
import com.example.ui.theme.TextMuted

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        setContent {
            StreamPlusTheme {
                StreamPlusApp()
            }
        }
    }
}

@Composable
fun StreamPlusApp(
    viewModel: StreamPlusViewModel = viewModel()
) {
    val showIntro by viewModel.showIntro.collectAsStateWithLifecycle()
    val activeTab by viewModel.activeTab.collectAsStateWithLifecycle()
    val feed by viewModel.homeFeed.collectAsStateWithLifecycle()
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val countdown by viewModel.countdown.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchYearFilter by viewModel.searchYearFilter.collectAsStateWithLifecycle()
    val selectedGenre by viewModel.selectedGenreFilter.collectAsStateWithLifecycle()
    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()
    val allMovies by viewModel.allMovies.collectAsStateWithLifecycle()
    val downloads by viewModel.downloads.collectAsStateWithLifecycle()
    val comingSoon by viewModel.comingSoonMovies.collectAsStateWithLifecycle()
    val selectedMovie by viewModel.selectedMovie.collectAsStateWithLifecycle()
    val playerMovie by viewModel.playerMovie.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.consumeSnackbar()
        }
    }

    if (activeTab != MainTab.HOME && playerMovie == null && !showIntro) {
        BackHandler {
            viewModel.selectTab(MainTab.HOME)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = CinemaObsidian,
            contentWindowInsets = WindowInsets.statusBars,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!showIntro && playerMovie == null) {
                    NavigationBar(
                        containerColor = CinemaSurface,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        val navColors = NavigationBarItemDefaults.colors(
                            selectedIconColor = StreamCrimson,
                            selectedTextColor = Color.White,
                            indicatorColor = CinemaSurfaceHighest,
                            unselectedIconColor = TextMuted,
                            unselectedTextColor = TextMuted
                        )

                        NavigationBarItem(
                            selected = activeTab == MainTab.HOME,
                            onClick = { viewModel.selectTab(MainTab.HOME) },
                            icon = {
                                Icon(
                                    imageVector = if (activeTab == MainTab.HOME) Icons.Filled.Home else Icons.Outlined.Home,
                                    contentDescription = "Home"
                                )
                            },
                            label = { Text("Home", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            colors = navColors,
                            modifier = Modifier.testTag("nav_home")
                        )

                        NavigationBarItem(
                            selected = activeTab == MainTab.WAITING,
                            onClick = { viewModel.selectTab(MainTab.WAITING) },
                            icon = {
                                BadgedBox(
                                    badge = {
                                        if (comingSoon.isNotEmpty()) {
                                            Badge(containerColor = StreamCrimson, contentColor = Color.White) {
                                                Text("${comingSoon.size}")
                                            }
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (activeTab == MainTab.WAITING) Icons.Filled.HourglassTop else Icons.Outlined.HourglassTop,
                                        contentDescription = "Waiting Dec 31"
                                    )
                                }
                            },
                            label = { Text("Waiting", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            colors = navColors,
                            modifier = Modifier.testTag("nav_waiting")
                        )

                        NavigationBarItem(
                            selected = activeTab == MainTab.SEARCH,
                            onClick = { viewModel.selectTab(MainTab.SEARCH) },
                            icon = {
                                Icon(
                                    imageVector = if (activeTab == MainTab.SEARCH) Icons.Filled.Search else Icons.Outlined.Search,
                                    contentDescription = "Search 1000 Movies"
                                )
                            },
                            label = { Text("1000+", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            colors = navColors,
                            modifier = Modifier.testTag("nav_search")
                        )

                        NavigationBarItem(
                            selected = activeTab == MainTab.DOWNLOADS,
                            onClick = { viewModel.selectTab(MainTab.DOWNLOADS) },
                            icon = {
                                BadgedBox(
                                    badge = {
                                        if (downloads.isNotEmpty()) {
                                            Badge(containerColor = StreamCrimson, contentColor = Color.White) {
                                                Text("${downloads.size}")
                                            }
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (activeTab == MainTab.DOWNLOADS) Icons.Filled.Download else Icons.Outlined.Download,
                                        contentDescription = "Downloads"
                                    )
                                }
                            },
                            label = { Text("Downloads", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            colors = navColors,
                            modifier = Modifier.testTag("nav_downloads")
                        )

                        NavigationBarItem(
                            selected = activeTab == MainTab.SETTINGS,
                            onClick = { viewModel.selectTab(MainTab.SETTINGS) },
                            icon = {
                                Icon(
                                    imageVector = if (activeTab == MainTab.SETTINGS) Icons.Filled.Settings else Icons.Outlined.Settings,
                                    contentDescription = "Settings"
                                )
                            },
                            label = { Text("Settings", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            colors = navColors,
                            modifier = Modifier.testTag("nav_settings")
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (activeTab) {
                    MainTab.HOME -> HomeScreen(
                        feed = feed,
                        selectedCity = settings.selectedCity,
                        countdown = countdown,
                        onMovieClick = viewModel::openMovieDetail,
                        onPlayClick = viewModel::playMovie,
                        onDownloadClick = { viewModel.startOrToggleDownload(it) },
                        onToggleMyList = viewModel::toggleMyList,
                        onToggleNotify = viewModel::toggleNotify,
                        onSelectGenre = viewModel::selectGenreFilter,
                        onOpenSearch = { viewModel.selectTab(MainTab.SEARCH) },
                        onOpenSettings = { viewModel.selectTab(MainTab.SETTINGS) },
                        onOpenWaitingTab = { viewModel.selectTab(MainTab.WAITING) },
                        onReplayIntro = viewModel::replayIntro
                    )

                    MainTab.WAITING -> WaitingListScreen(
                        waitingMovies = comingSoon,
                        countdown = countdown,
                        onMovieClick = viewModel::openMovieDetail,
                        onToggleNotify = viewModel::toggleNotify
                    )

                    MainTab.SEARCH -> SearchCatalogScreen(
                        query = searchQuery,
                        yearFilter = searchYearFilter,
                        selectedGenre = selectedGenre,
                        results = searchResults,
                        totalCount = allMovies.size,
                        onQueryChange = viewModel::updateSearchQuery,
                        onYearFilterChange = viewModel::updateSearchYearFilter,
                        onGenreChange = viewModel::selectGenreFilter,
                        onMovieClick = viewModel::openMovieDetail,
                        onPlayClick = viewModel::playMovie,
                        onDownloadClick = { viewModel.startOrToggleDownload(it) }
                    )

                    MainTab.DOWNLOADS -> DownloadsScreen(
                        downloads = downloads,
                        suggestedMovies = allMovies.filter {
                            !it.isComingSoon && it.downloadState == MovieEntity.DOWNLOAD_NONE
                        },
                        settings = settings,
                        onMovieClick = viewModel::openMovieDetail,
                        onPlayClick = viewModel::playMovie,
                        onDownloadAction = { viewModel.startOrToggleDownload(it) },
                        onDeleteDownload = viewModel::deleteDownload,
                        onOpenDownloadSettings = { viewModel.selectTab(MainTab.SETTINGS) }
                    )

                    MainTab.SETTINGS -> SettingsScreen(
                        settings = settings,
                        downloadedCount = downloads.count { it.downloadState == MovieEntity.DOWNLOAD_COMPLETED },
                        totalCatalogCount = allMovies.size,
                        onSelectCity = viewModel::setCity,
                        onSelectLanguage = viewModel::setAppLanguage,
                        onSelectCellularMode = viewModel::setCellularDataUsage,
                        onToggleAutoplayNext = viewModel::setAutoplayNext,
                        onToggleAutoplayPreviews = viewModel::setAutoplayPreviews,
                        onToggleHdr = viewModel::setHdrPlayback,
                        onSelectSpeed = viewModel::setPlaybackSpeed,
                        onToggleWifiOnlyDownload = viewModel::setWifiOnlyDownload,
                        onToggleSmartDownloads = viewModel::setSmartDownloads,
                        onSelectDownloadQuality = viewModel::setDownloadQuality,
                        onSelectDownloadLocation = viewModel::setDownloadLocation,
                        onClearAllDownloads = viewModel::clearAllDownloads,
                        onToggleReleaseAlerts = viewModel::setReleaseAlerts,
                        onToggleMaturityLock = viewModel::setMaturityLock,
                        onReplayIntro = viewModel::replayIntro
                    )
                }
            }
        }

        // Movie Details Modal Bottom Sheet
        selectedMovie?.let { movie ->
            MovieDetailSheet(
                movie = movie,
                defaultDownloadQuality = settings.downloadQuality,
                countdown = countdown,
                onDismiss = viewModel::closeMovieDetail,
                onPlay = viewModel::playMovie,
                onToggleMyList = viewModel::toggleMyList,
                onToggleNotify = viewModel::toggleNotify,
                onDownloadAction = { m, quality -> viewModel.startOrToggleDownload(m, quality) },
                onDeleteDownload = viewModel::deleteDownload
            )
        }

        // Fullscreen Cinema Player
        playerMovie?.let { movie ->
            CinemaPlayerScreen(
                movie = movie,
                initialSpeed = settings.playbackSpeed,
                hdrEnabled = settings.hdrPlayback,
                onClose = viewModel::closePlayer
            )
        }

        // Netflix-style Kinetic Intro featuring ONLY "STREAM PLUS"
        AnimatedVisibility(
            visible = showIntro,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            StreamPlusIntroScreen(
                onIntroFinished = viewModel::finishIntro
            )
        }
    }
}
