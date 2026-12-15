package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Hd
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.SdStorage
import androidx.compose.material.icons.filled.SignalCellularAlt
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.settings.StreamPlusSettings
import com.example.ui.theme.BebasNeueFamily
import com.example.ui.theme.CinemaDivider
import com.example.ui.theme.CinemaEmerald
import com.example.ui.theme.CinemaObsidian
import com.example.ui.theme.CinemaSurface
import com.example.ui.theme.CinemaSurfaceElevated
import com.example.ui.theme.StreamCrimson
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun SettingsScreen(
    settings: StreamPlusSettings,
    downloadedCount: Int,
    totalCatalogCount: Int,
    onSelectCity: (String) -> Unit,
    onSelectLanguage: (String) -> Unit,
    onSelectCellularMode: (String) -> Unit,
    onToggleAutoplayNext: (Boolean) -> Unit,
    onToggleAutoplayPreviews: (Boolean) -> Unit,
    onToggleHdr: (Boolean) -> Unit,
    onSelectSpeed: (Float) -> Unit,
    onToggleWifiOnlyDownload: (Boolean) -> Unit,
    onToggleSmartDownloads: (Boolean) -> Unit,
    onSelectDownloadQuality: (String) -> Unit,
    onSelectDownloadLocation: (String) -> Unit,
    onClearAllDownloads: () -> Unit,
    onToggleReleaseAlerts: (Boolean) -> Unit,
    onToggleMaturityLock: (Boolean) -> Unit,
    onReplayIntro: () -> Unit
) {
    var activePicker by remember { mutableStateOf<String?>(null) }
    var confirmClearDownloads by remember { mutableStateOf(false) }

    val cityOptions = listOf(
        "Mumbai", "Delhi", "Bengaluru", "Hyderabad", "Chennai",
        "Kolkata", "Pune", "Jaipur", "Ahmedabad", "New York", "London", "Tokyo", "Dubai"
    )
    val languageOptions = listOf("English", "Hindi", "English + Hindi Subtitles")
    val cellularOptions = listOf("Automatic", "Wi-Fi Only", "Save Data", "Maximum Data")
    val qualityOptions = listOf("Standard (720p)", "High (1080p)", "Ultra (4K HDR)")
    val locationOptions = listOf("Internal Storage", "SD Card")
    val speedOptions = listOf(0.75f, 1.0f, 1.25f, 1.5f)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CinemaObsidian),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "APP SETTINGS",
                fontFamily = BebasNeueFamily,
                fontSize = 30.sp,
                color = TextPrimary,
                letterSpacing = 1.sp
            )
            Text(
                text = "Stream Plus playback, downloads, and city preferences",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }

        // City & Region Section (Explicitly requested: "City" in Settings!)
        item {
            SettingsSectionHeader("CITY & REGION")
            SettingsGroupCard {
                SettingsRowItem(
                    icon = Icons.Filled.LocationCity,
                    title = "City",
                    subtitle = "${settings.selectedCity} • Localizes Top 10 & regional picks",
                    onClick = { activePicker = "city" },
                    modifier = Modifier.testTag("settings_city_row")
                )
                HorizontalDivider(color = CinemaDivider)
                SettingsRowItem(
                    icon = Icons.Filled.Language,
                    title = "Display & Audio Language",
                    subtitle = settings.appLanguage,
                    onClick = { activePicker = "language" }
                )
            }
        }

        // Netflix-style Video Playback Section
        item {
            SettingsSectionHeader("VIDEO PLAYBACK")
            SettingsGroupCard {
                SettingsRowItem(
                    icon = Icons.Filled.SignalCellularAlt,
                    title = "Cellular Data Usage",
                    subtitle = settings.cellularDataUsage,
                    onClick = { activePicker = "cellular" }
                )
                HorizontalDivider(color = CinemaDivider)
                SettingsSwitchItem(
                    icon = Icons.Filled.PlayCircle,
                    title = "Autoplay Next Movie",
                    subtitle = "Automatically queue related 2026 titles",
                    checked = settings.autoplayNext,
                    onCheckedChange = onToggleAutoplayNext
                )
                HorizontalDivider(color = CinemaDivider)
                SettingsSwitchItem(
                    icon = Icons.Filled.Movie,
                    title = "Autoplay Previews",
                    subtitle = "Preview featured banners while browsing",
                    checked = settings.autoplayPreviews,
                    onCheckedChange = onToggleAutoplayPreviews
                )
                HorizontalDivider(color = CinemaDivider)
                SettingsSwitchItem(
                    icon = Icons.Filled.Hd,
                    title = "HDR10+ & Dolby Vision",
                    subtitle = "Higher contrast and peak cinema brightness",
                    checked = settings.hdrPlayback,
                    onCheckedChange = onToggleHdr
                )
                HorizontalDivider(color = CinemaDivider)
                SettingsRowItem(
                    icon = Icons.Filled.Speed,
                    title = "Default Playback Speed",
                    subtitle = "${settings.playbackSpeed}x",
                    onClick = { activePicker = "speed" }
                )
            }
        }

        // Netflix-style Downloads Section
        item {
            SettingsSectionHeader("DOWNLOADS")
            SettingsGroupCard {
                SettingsSwitchItem(
                    icon = Icons.Filled.Wifi,
                    title = "Wi-Fi Only",
                    subtitle = "Download movies only when connected to Wi-Fi",
                    checked = settings.wifiOnlyDownload,
                    onCheckedChange = onToggleWifiOnlyDownload
                )
                HorizontalDivider(color = CinemaDivider)
                SettingsSwitchItem(
                    icon = Icons.Filled.AutoAwesome,
                    title = "Smart Downloads",
                    subtitle = "Automatically replace watched offline movies",
                    checked = settings.smartDownloads,
                    onCheckedChange = onToggleSmartDownloads
                )
                HorizontalDivider(color = CinemaDivider)
                SettingsRowItem(
                    icon = Icons.Filled.Download,
                    title = "Download Video Quality",
                    subtitle = settings.downloadQuality,
                    onClick = { activePicker = "quality" },
                    modifier = Modifier.testTag("settings_download_quality_row")
                )
                HorizontalDivider(color = CinemaDivider)
                SettingsRowItem(
                    icon = Icons.Filled.SdStorage,
                    title = "Download Location",
                    subtitle = settings.downloadLocation,
                    onClick = { activePicker = "location" }
                )
                HorizontalDivider(color = CinemaDivider)
                SettingsRowItem(
                    icon = Icons.Filled.DeleteSweep,
                    title = "Delete All Downloads",
                    subtitle = "$downloadedCount offline titles stored",
                    iconTint = StreamCrimson,
                    onClick = { confirmClearDownloads = true }
                )
            }
        }

        // Notifications & Controls
        item {
            SettingsSectionHeader("NOTIFICATIONS & CONTROLS")
            SettingsGroupCard {
                SettingsSwitchItem(
                    icon = Icons.Filled.NotificationsActive,
                    title = "Dec 31 Waiting Release Alerts",
                    subtitle = "Notify for Jumanji: Open World, Bharat & Samudra",
                    checked = settings.releaseAlerts,
                    onCheckedChange = onToggleReleaseAlerts
                )
                HorizontalDivider(color = CinemaDivider)
                SettingsSwitchItem(
                    icon = Icons.Filled.Lock,
                    title = "Maturity Rating Lock (16+)",
                    subtitle = "Require confirmation for mature-rated titles",
                    checked = settings.maturityLock,
                    onCheckedChange = onToggleMaturityLock
                )
            }
        }

        // About & Intro Replay
        item {
            SettingsSectionHeader("ABOUT STREAM PLUS")
            SettingsGroupCard {
                SettingsRowItem(
                    icon = Icons.Filled.Replay,
                    title = "Replay Stream Plus Intro",
                    subtitle = "Play the Stream Plus signature opening animation",
                    iconTint = StreamCrimson,
                    onClick = onReplayIntro,
                    modifier = Modifier.testTag("settings_replay_intro_row")
                )
                HorizontalDivider(color = CinemaDivider)
                SettingsRowItem(
                    icon = Icons.Filled.Info,
                    title = "Stream Plus Version 2.6.0",
                    subtitle = "Catalog: $totalCatalogCount Movies • 2026 Edition",
                    onClick = {}
                )
            }
        }
    }

    // Option Picker Dialogs
    when (activePicker) {
        "city" -> SelectionDialog(
            title = "Select Your City",
            options = cityOptions,
            selected = settings.selectedCity,
            onSelect = {
                onSelectCity(it)
                activePicker = null
            },
            onDismiss = { activePicker = null }
        )
        "language" -> SelectionDialog(
            title = "Display & Audio Language",
            options = languageOptions,
            selected = settings.appLanguage,
            onSelect = {
                onSelectLanguage(it)
                activePicker = null
            },
            onDismiss = { activePicker = null }
        )
        "cellular" -> SelectionDialog(
            title = "Cellular Data Usage",
            options = cellularOptions,
            selected = settings.cellularDataUsage,
            onSelect = {
                onSelectCellularMode(it)
                activePicker = null
            },
            onDismiss = { activePicker = null }
        )
        "quality" -> SelectionDialog(
            title = "Download Video Quality",
            options = qualityOptions,
            selected = settings.downloadQuality,
            onSelect = {
                onSelectDownloadQuality(it)
                activePicker = null
            },
            onDismiss = { activePicker = null }
        )
        "location" -> SelectionDialog(
            title = "Download Location",
            options = locationOptions,
            selected = settings.downloadLocation,
            onSelect = {
                onSelectDownloadLocation(it)
                activePicker = null
            },
            onDismiss = { activePicker = null }
        )
        "speed" -> SelectionDialog(
            title = "Default Playback Speed",
            options = speedOptions.map { "${it}x" },
            selected = "${settings.playbackSpeed}x",
            onSelect = { label ->
                onSelectSpeed(label.removeSuffix("x").toFloatOrNull() ?: 1.0f)
                activePicker = null
            },
            onDismiss = { activePicker = null }
        )
    }

    if (confirmClearDownloads) {
        AlertDialog(
            onDismissRequest = { confirmClearDownloads = false },
            containerColor = CinemaSurfaceElevated,
            titleContentColor = TextPrimary,
            textContentColor = TextSecondary,
            title = { Text("Delete All Downloads?") },
            text = { Text("This will remove all $downloadedCount offline movies from your device storage.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onClearAllDownloads()
                        confirmClearDownloads = false
                    }
                ) {
                    Text("Delete", color = StreamCrimson, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmClearDownloads = false }) {
                    Text("Cancel", color = TextPrimary)
                }
            }
        )
    }
}

@Composable
private fun SettingsSectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
        color = TextMuted,
        modifier = Modifier.padding(start = 4.dp, bottom = 6.dp)
    )
}

@Composable
private fun SettingsGroupCard(content: @Composable () -> Unit) {
    Surface(
        color = CinemaSurface,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, CinemaDivider),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column { content() }
    }
}

@Composable
private fun SettingsRowItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    iconTint: Color = TextPrimary,
    onClick: () -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(22.dp)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }
        Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = TextMuted
        )
    }
}

@Composable
private fun SettingsSwitchItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = TextPrimary,
            modifier = Modifier.size(22.dp)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = StreamCrimson,
                uncheckedThumbColor = TextSecondary,
                uncheckedTrackColor = CinemaSurfaceElevated
            )
        )
    }
}

@Composable
private fun SelectionDialog(
    title: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CinemaSurfaceElevated,
        titleContentColor = TextPrimary,
        title = { Text(text = title, style = MaterialTheme.typography.titleLarge) },
        text = {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(options) { option ->
                    val isSelected = option == selected
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelect(option) }
                            .padding(vertical = 10.dp, horizontal = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = option,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            ),
                            color = if (isSelected) StreamCrimson else TextPrimary
                        )
                        if (isSelected) {
                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = "Selected",
                                tint = CinemaEmerald,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close", color = TextPrimary)
            }
        }
    )
}
