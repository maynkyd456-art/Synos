package com.example.data.repository

import com.example.data.local.MovieDao
import com.example.data.model.MovieEntity
import com.example.data.seed.MovieCatalogSeeder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class MovieRepository(private val movieDao: MovieDao) {

    val allMovies: Flow<List<MovieEntity>> = movieDao.observeAllMovies()
    val movieCount: Flow<Int> = movieDao.observeMovieCount()
    val downloads: Flow<List<MovieEntity>> = movieDao.observeDownloads()
    val comingSoon: Flow<List<MovieEntity>> = movieDao.observeComingSoon()
    val myList: Flow<List<MovieEntity>> = movieDao.observeMyList()

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        if (movieDao.getMovieCountSync() < MovieCatalogSeeder.TOTAL_CATALOG_COUNT) {
            movieDao.insertAll(MovieCatalogSeeder.buildCatalog())
        }
    }

    suspend fun toggleMyList(movie: MovieEntity) = withContext(Dispatchers.IO) {
        movieDao.updateMyList(movie.id, !movie.isInMyList)
    }

    suspend fun toggleNotify(movie: MovieEntity) = withContext(Dispatchers.IO) {
        movieDao.updateNotify(movie.id, !movie.isNotifyEnabled)
    }

    suspend fun updateDownload(
        movieId: Int,
        state: Int,
        progress: Int,
        quality: String
    ) = withContext(Dispatchers.IO) {
        movieDao.updateDownloadState(movieId, state, progress, quality)
    }

    suspend fun clearAllDownloads() = withContext(Dispatchers.IO) {
        movieDao.clearAllDownloads()
    }
}
