package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.MovieEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MovieDao {
    @Query("SELECT * FROM movies ORDER BY id ASC")
    fun observeAllMovies(): Flow<List<MovieEntity>>

    @Query("SELECT COUNT(*) FROM movies")
    fun observeMovieCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM movies")
    suspend fun getMovieCountSync(): Int

    @Query("SELECT * FROM movies WHERE downloadState > 0 ORDER BY downloadState ASC, id ASC")
    fun observeDownloads(): Flow<List<MovieEntity>>

    @Query("SELECT * FROM movies WHERE isComingSoon = 1 ORDER BY id ASC")
    fun observeComingSoon(): Flow<List<MovieEntity>>

    @Query("SELECT * FROM movies WHERE isInMyList = 1 ORDER BY id ASC")
    fun observeMyList(): Flow<List<MovieEntity>>

    @Query("SELECT * FROM movies WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): MovieEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(movies: List<MovieEntity>)

    @Query("UPDATE movies SET isInMyList = :inList WHERE id = :id")
    suspend fun updateMyList(id: Int, inList: Boolean)

    @Query("UPDATE movies SET isNotifyEnabled = :notify WHERE id = :id")
    suspend fun updateNotify(id: Int, notify: Boolean)

    @Query("UPDATE movies SET downloadState = :state, downloadProgress = :progress, downloadQuality = :quality WHERE id = :id")
    suspend fun updateDownloadState(id: Int, state: Int, progress: Int, quality: String)

    @Query("UPDATE movies SET downloadState = 0, downloadProgress = 0")
    suspend fun clearAllDownloads()
}
