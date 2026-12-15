package com.example.data.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.streamPlusDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "stream_plus_settings"
)

data class StreamPlusSettings(
    val selectedCity: String = "Mumbai",
    val appLanguage: String = "English",
    val cellularDataUsage: String = "Automatic",
    val autoplayNext: Boolean = true,
    val autoplayPreviews: Boolean = true,
    val hdrPlayback: Boolean = true,
    val wifiOnlyDownload: Boolean = true,
    val smartDownloads: Boolean = true,
    val downloadQuality: String = "High (1080p)",
    val downloadLocation: String = "Internal Storage",
    val releaseAlerts: Boolean = true,
    val maturityLock: Boolean = false,
    val playbackSpeed: Float = 1.0f
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val SELECTED_CITY = stringPreferencesKey("selected_city")
        val APP_LANGUAGE = stringPreferencesKey("app_language")
        val CELLULAR_DATA = stringPreferencesKey("cellular_data")
        val AUTOPLAY_NEXT = booleanPreferencesKey("autoplay_next")
        val AUTOPLAY_PREVIEWS = booleanPreferencesKey("autoplay_previews")
        val HDR_PLAYBACK = booleanPreferencesKey("hdr_playback")
        val WIFI_ONLY_DOWNLOAD = booleanPreferencesKey("wifi_only_download")
        val SMART_DOWNLOADS = booleanPreferencesKey("smart_downloads")
        val DOWNLOAD_QUALITY = stringPreferencesKey("download_quality")
        val DOWNLOAD_LOCATION = stringPreferencesKey("download_location")
        val RELEASE_ALERTS = booleanPreferencesKey("release_alerts")
        val MATURITY_LOCK = booleanPreferencesKey("maturity_lock")
        val PLAYBACK_SPEED = floatPreferencesKey("playback_speed")
    }

    val settingsFlow: Flow<StreamPlusSettings> = context.streamPlusDataStore.data.map { prefs ->
        StreamPlusSettings(
            selectedCity = prefs[Keys.SELECTED_CITY] ?: "Mumbai",
            appLanguage = prefs[Keys.APP_LANGUAGE] ?: "English",
            cellularDataUsage = prefs[Keys.CELLULAR_DATA] ?: "Automatic",
            autoplayNext = prefs[Keys.AUTOPLAY_NEXT] ?: true,
            autoplayPreviews = prefs[Keys.AUTOPLAY_PREVIEWS] ?: true,
            hdrPlayback = prefs[Keys.HDR_PLAYBACK] ?: true,
            wifiOnlyDownload = prefs[Keys.WIFI_ONLY_DOWNLOAD] ?: true,
            smartDownloads = prefs[Keys.SMART_DOWNLOADS] ?: true,
            downloadQuality = prefs[Keys.DOWNLOAD_QUALITY] ?: "High (1080p)",
            downloadLocation = prefs[Keys.DOWNLOAD_LOCATION] ?: "Internal Storage",
            releaseAlerts = prefs[Keys.RELEASE_ALERTS] ?: true,
            maturityLock = prefs[Keys.MATURITY_LOCK] ?: false,
            playbackSpeed = prefs[Keys.PLAYBACK_SPEED] ?: 1.0f
        )
    }

    suspend fun setCity(city: String) {
        context.streamPlusDataStore.edit { it[Keys.SELECTED_CITY] = city }
    }

    suspend fun setAppLanguage(language: String) {
        context.streamPlusDataStore.edit { it[Keys.APP_LANGUAGE] = language }
    }

    suspend fun setCellularDataUsage(mode: String) {
        context.streamPlusDataStore.edit { it[Keys.CELLULAR_DATA] = mode }
    }

    suspend fun setAutoplayNext(enabled: Boolean) {
        context.streamPlusDataStore.edit { it[Keys.AUTOPLAY_NEXT] = enabled }
    }

    suspend fun setAutoplayPreviews(enabled: Boolean) {
        context.streamPlusDataStore.edit { it[Keys.AUTOPLAY_PREVIEWS] = enabled }
    }

    suspend fun setHdrPlayback(enabled: Boolean) {
        context.streamPlusDataStore.edit { it[Keys.HDR_PLAYBACK] = enabled }
    }

    suspend fun setWifiOnlyDownload(enabled: Boolean) {
        context.streamPlusDataStore.edit { it[Keys.WIFI_ONLY_DOWNLOAD] = enabled }
    }

    suspend fun setSmartDownloads(enabled: Boolean) {
        context.streamPlusDataStore.edit { it[Keys.SMART_DOWNLOADS] = enabled }
    }

    suspend fun setDownloadQuality(quality: String) {
        context.streamPlusDataStore.edit { it[Keys.DOWNLOAD_QUALITY] = quality }
    }

    suspend fun setDownloadLocation(location: String) {
        context.streamPlusDataStore.edit { it[Keys.DOWNLOAD_LOCATION] = location }
    }

    suspend fun setReleaseAlerts(enabled: Boolean) {
        context.streamPlusDataStore.edit { it[Keys.RELEASE_ALERTS] = enabled }
    }

    suspend fun setMaturityLock(enabled: Boolean) {
        context.streamPlusDataStore.edit { it[Keys.MATURITY_LOCK] = enabled }
    }

    suspend fun setPlaybackSpeed(speed: Float) {
        context.streamPlusDataStore.edit { it[Keys.PLAYBACK_SPEED] = speed }
    }
}
