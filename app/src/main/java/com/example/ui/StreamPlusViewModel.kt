package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.MovieDatabase
import com.example.data.model.MovieEntity
import com.example.data.repository.MovieRepository
import com.example.data.settings.StreamPlusSettings
import com.example.data.settings.UserPreferencesRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.concurrent.ConcurrentHashMap

enum class MainTab {
    HOME,
    WAITING,
    SEARCH,
    DOWNLOADS,
    SETTINGS
}

data class CountdownState(
    val days: Long = 17,
    val hours: Long = 5,
    val minutes: Long = 20,
    val seconds: Long = 0,
    val label: String = "Releases Dec 31, 2026"
)

data class HomeFeedState(
    val isLoading: Boolean = true,
    val totalCatalogCount: Int = 0,
    val heroMovies: List<MovieEntity> = emptyList(),
    val new2026Releases: List<MovieEntity> = emptyList(),
    val topTenInCity: List<MovieEntity> = emptyList(),
    val waitingDec31Movies: List<MovieEntity> = emptyList(),
    val trendingNow: List<MovieEntity> = emptyList(),
    val actionSciFi: List<MovieEntity> = emptyList(),
    val epicDrama: List<MovieEntity> = emptyList(),
    val animeAndAnimation: List<MovieEntity> = emptyList(),
    val myList: List<MovieEntity> = emptyList(),
    val selectedGenreFilter: String = "All"
)

class StreamPlusViewModel(application: Application) : AndroidViewModel(application) {

    private val database = MovieDatabase.getInstance(application)
    private val movieRepo = MovieRepository(database.movieDao())
    private val prefsRepo = UserPreferencesRepository(application)

    private val _showIntro = MutableStateFlow(true)
    val showIntro: StateFlow<Boolean> = _showIntro.asStateFlow()

    private val _activeTab = MutableStateFlow(MainTab.HOME)
    val activeTab: StateFlow<MainTab> = _activeTab.asStateFlow()

    private val _selectedGenreFilter = MutableStateFlow("All")
    val selectedGenreFilter: StateFlow<String> = _selectedGenreFilter.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchYearFilter = MutableStateFlow("All")
    val searchYearFilter: StateFlow<String> = _searchYearFilter.asStateFlow()

    private val _selectedMovieId = MutableStateFlow<Int?>(null)
    private val _playerMovieId = MutableStateFlow<Int?>(null)

    private val _countdown = MutableStateFlow(computeDec31Countdown())
    val countdown: StateFlow<CountdownState> = _countdown.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    private val activeDownloadJobs = ConcurrentHashMap<Int, Job>()

    val settings: StateFlow<StreamPlusSettings> = prefsRepo.settingsFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = StreamPlusSettings()
        )

    val allMovies: StateFlow<List<MovieEntity>> = movieRepo.allMovies
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val downloads: StateFlow<List<MovieEntity>> = movieRepo.downloads
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val comingSoonMovies: StateFlow<List<MovieEntity>> = movieRepo.comingSoon
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val selectedMovie: StateFlow<MovieEntity?> = combine(allMovies, _selectedMovieId) { list, id ->
        if (id == null) null else list.firstOrNull { it.id == id }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val playerMovie: StateFlow<MovieEntity?> = combine(allMovies, _playerMovieId) { list, id ->
        if (id == null) null else list.firstOrNull { it.id == id }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val homeFeed: StateFlow<HomeFeedState> = combine(
        allMovies,
        settings,
        _selectedGenreFilter
    ) { movies, currentSettings, genreFilter ->
        if (movies.isEmpty()) {
            HomeFeedState(isLoading = true)
        } else {
            val released = movies.filter { !it.isComingSoon }
            val filteredReleased = if (genreFilter == "All") {
                released
            } else {
                released.filter { it.genre.equals(genreFilter, ignoreCase = true) }
            }

            val city = currentSettings.selectedCity
            val cityPreferred = released
                .sortedByDescending { movie ->
                    val cityBoost = if (movie.cityTags.contains(city, ignoreCase = true)) 100 else 0
                    val rankBoost = if (movie.topTenRank > 0) (15 - movie.topTenRank) else 0
                    cityBoost + rankBoost + (movie.rating * 5).toInt()
                }
                .take(10)

            val heroCandidates = listOfNotNull(
                movies.firstOrNull { it.id == 1 }, // Avengers: Doomsday
                movies.firstOrNull { it.id == 2 }, // Godzilla Minus Zero
                movies.firstOrNull { it.id == 6 }, // Spider-Man: Brand New Day
                movies.firstOrNull { it.id == 7 }, // Dune: Messiah
                movies.firstOrNull { it.id == 3 }  // Jumanji: Open World (Waiting)
            )

            HomeFeedState(
                isLoading = false,
                totalCatalogCount = movies.size,
                heroMovies = heroCandidates,
                new2026Releases = filteredReleased.filter { it.releaseYear == 2026 }.take(24),
                topTenInCity = cityPreferred,
                waitingDec31Movies = movies.filter { it.isComingSoon },
                trendingNow = filteredReleased.filter { it.isTrending }.take(20),
                actionSciFi = filteredReleased.filter {
                    it.genre in listOf("Action", "Sci-Fi", "Kaiju")
                }.take(20),
                epicDrama = filteredReleased.filter {
                    it.genre in listOf("Epic", "Drama", "Adventure", "Thriller")
                }.take(20),
                animeAndAnimation = filteredReleased.filter {
                    it.genre in listOf("Animation", "Fantasy", "Horror")
                }.take(20),
                myList = movies.filter { it.isInMyList },
                selectedGenreFilter = genreFilter
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomeFeedState(isLoading = true)
    )

    val searchResults: StateFlow<List<MovieEntity>> = combine(
        allMovies,
        _searchQuery,
        _searchYearFilter,
        _selectedGenreFilter
    ) { movies, query, yearFilter, genre ->
        val q = query.trim().lowercase()
        movies.filter { movie ->
            val matchesQuery = q.isEmpty() ||
                movie.title.lowercase().contains(q) ||
                movie.genre.lowercase().contains(q) ||
                movie.castList.lowercase().contains(q) ||
                movie.language.lowercase().contains(q) ||
                movie.director.lowercase().contains(q)
            val matchesYear = when (yearFilter) {
                "2026" -> movie.releaseYear == 2026 && !movie.isComingSoon
                "Waiting Dec 31" -> movie.isComingSoon
                "2025 & Older" -> movie.releaseYear < 2026
                else -> true
            }
            val matchesGenre = genre == "All" || movie.genre.equals(genre, ignoreCase = true)
            matchesQuery && matchesYear && matchesGenre
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    init {
        viewModelScope.launch {
            movieRepo.ensureSeeded()
        }
        viewModelScope.launch {
            while (true) {
                _countdown.value = computeDec31Countdown()
                delay(1000L)
            }
        }
    }

    fun finishIntro() {
        _showIntro.value = false
    }

    fun replayIntro() {
        _showIntro.value = true
    }

    fun selectTab(tab: MainTab) {
        _activeTab.value = tab
    }

    fun selectGenreFilter(genre: String) {
        _selectedGenreFilter.value = genre
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun updateSearchYearFilter(filter: String) {
        _searchYearFilter.value = filter
    }

    fun openMovieDetail(movie: MovieEntity) {
        _selectedMovieId.value = movie.id
    }

    fun closeMovieDetail() {
        _selectedMovieId.value = null
    }

    fun playMovie(movie: MovieEntity) {
        if (movie.isComingSoon) {
            _snackbarMessage.value = "${movie.title} is in Waiting Queue until Dec 31, 2026."
            return
        }
        _selectedMovieId.value = null
        _playerMovieId.value = movie.id
    }

    fun closePlayer() {
        _playerMovieId.value = null
    }

    fun toggleMyList(movie: MovieEntity) {
        viewModelScope.launch {
            movieRepo.toggleMyList(movie)
            _snackbarMessage.value = if (!movie.isInMyList) {
                "Added \"${movie.title}\" to My List"
            } else {
                "Removed \"${movie.title}\" from My List"
            }
        }
    }

    fun toggleNotify(movie: MovieEntity) {
        viewModelScope.launch {
            movieRepo.toggleNotify(movie)
            _snackbarMessage.value = if (!movie.isNotifyEnabled) {
                "Reminder set for ${movie.title} (Dec 31, 2026)"
            } else {
                "Reminder turned off for ${movie.title}"
            }
        }
    }

    fun startOrToggleDownload(movie: MovieEntity, overrideQuality: String? = null) {
        if (movie.isComingSoon) {
            toggleNotify(movie)
            return
        }
        val quality = overrideQuality ?: settings.value.downloadQuality
        when (movie.downloadState) {
            MovieEntity.DOWNLOAD_ACTIVE -> {
                activeDownloadJobs.remove(movie.id)?.cancel()
                viewModelScope.launch {
                    movieRepo.updateDownload(
                        movie.id,
                        MovieEntity.DOWNLOAD_PAUSED,
                        movie.downloadProgress,
                        quality
                    )
                }
            }
            MovieEntity.DOWNLOAD_COMPLETED -> {
                _snackbarMessage.value = "\"${movie.title}\" is ready for offline playback."
            }
            else -> {
                val startPct = if (movie.downloadState == MovieEntity.DOWNLOAD_PAUSED) {
                    movie.downloadProgress.coerceIn(5, 95)
                } else {
                    0
                }
                activeDownloadJobs.remove(movie.id)?.cancel()
                val job = viewModelScope.launch {
                    movieRepo.updateDownload(movie.id, MovieEntity.DOWNLOAD_ACTIVE, startPct, quality)
                    var progress = startPct
                    while (progress < 100) {
                        delay(160L)
                        progress = (progress + 8).coerceAtMost(100)
                        val state = if (progress >= 100) {
                            MovieEntity.DOWNLOAD_COMPLETED
                        } else {
                            MovieEntity.DOWNLOAD_ACTIVE
                        }
                        movieRepo.updateDownload(movie.id, state, progress, quality)
                    }
                    activeDownloadJobs.remove(movie.id)
                    _snackbarMessage.value = "Downloaded \"${movie.title}\" ($quality)"
                }
                activeDownloadJobs[movie.id] = job
            }
        }
    }

    fun deleteDownload(movie: MovieEntity) {
        activeDownloadJobs.remove(movie.id)?.cancel()
        viewModelScope.launch {
            movieRepo.updateDownload(movie.id, MovieEntity.DOWNLOAD_NONE, 0, movie.downloadQuality)
            _snackbarMessage.value = "Deleted offline file for \"${movie.title}\""
        }
    }

    fun clearAllDownloads() {
        activeDownloadJobs.values.forEach { it.cancel() }
        activeDownloadJobs.clear()
        viewModelScope.launch {
            movieRepo.clearAllDownloads()
            _snackbarMessage.value = "All downloaded movies cleared"
        }
    }

    fun consumeSnackbar() {
        _snackbarMessage.value = null
    }

    // Settings updates
    fun setCity(city: String) = viewModelScope.launch {
        prefsRepo.setCity(city)
        _snackbarMessage.value = "City updated to $city"
    }

    fun setAppLanguage(lang: String) = viewModelScope.launch { prefsRepo.setAppLanguage(lang) }
    fun setCellularDataUsage(mode: String) = viewModelScope.launch { prefsRepo.setCellularDataUsage(mode) }
    fun setAutoplayNext(enabled: Boolean) = viewModelScope.launch { prefsRepo.setAutoplayNext(enabled) }
    fun setAutoplayPreviews(enabled: Boolean) = viewModelScope.launch { prefsRepo.setAutoplayPreviews(enabled) }
    fun setHdrPlayback(enabled: Boolean) = viewModelScope.launch { prefsRepo.setHdrPlayback(enabled) }
    fun setWifiOnlyDownload(enabled: Boolean) = viewModelScope.launch { prefsRepo.setWifiOnlyDownload(enabled) }
    fun setSmartDownloads(enabled: Boolean) = viewModelScope.launch { prefsRepo.setSmartDownloads(enabled) }
    fun setDownloadQuality(quality: String) = viewModelScope.launch { prefsRepo.setDownloadQuality(quality) }
    fun setDownloadLocation(loc: String) = viewModelScope.launch { prefsRepo.setDownloadLocation(loc) }
    fun setReleaseAlerts(enabled: Boolean) = viewModelScope.launch { prefsRepo.setReleaseAlerts(enabled) }
    fun setMaturityLock(enabled: Boolean) = viewModelScope.launch { prefsRepo.setMaturityLock(enabled) }
    fun setPlaybackSpeed(speed: Float) = viewModelScope.launch { prefsRepo.setPlaybackSpeed(speed) }

    private fun computeDec31Countdown(): CountdownState {
        val target = Calendar.getInstance().apply {
            set(2026, Calendar.DECEMBER, 31, 23, 59, 59)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
        val now = System.currentTimeMillis()
        val diff = (target - now).coerceAtLeast(0L)
        val totalSeconds = diff / 1000L
        val days = totalSeconds / 86400L
        val hours = (totalSeconds % 86400L) / 3600L
        val minutes = (totalSeconds % 3600L) / 60L
        val seconds = totalSeconds % 60L
        return CountdownState(
            days = days,
            hours = hours,
            minutes = minutes,
            seconds = seconds,
            label = if (diff == 0L) "Unlocking Today!" else "Releasing 31 Dec 2026"
        )
    }
}
