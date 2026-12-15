package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movies")
data class MovieEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val releaseYear: Int,
    val genre: String,
    val language: String,
    val durationMinutes: Int,
    val rating: Double,
    val maturityRating: String,
    val synopsis: String,
    val castList: String,
    val director: String,
    val qualityTag: String,
    val posterKey: String,
    val accentHex: Long,
    val isTrending: Boolean,
    val isTopTen: Boolean,
    val topTenRank: Int,
    val isComingSoon: Boolean,
    val releaseDateLabel: String,
    val isNotifyEnabled: Boolean = false,
    val isInMyList: Boolean = false,
    val downloadState: Int = DOWNLOAD_NONE,
    val downloadProgress: Int = 0,
    val downloadQuality: String = "High (1080p)",
    val fileSizeMb: Int = 1650,
    val cityTags: String = "All"
) {
    companion object {
        const val DOWNLOAD_NONE = 0
        const val DOWNLOAD_ACTIVE = 1
        const val DOWNLOAD_COMPLETED = 2
        const val DOWNLOAD_PAUSED = 3
    }
}
