package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val StreamPlusColorScheme = darkColorScheme(
    primary = StreamCrimson,
    onPrimary = Color.White,
    primaryContainer = StreamCrimsonDeep,
    onPrimaryContainer = Color.White,
    secondary = CinemaGold,
    onSecondary = CinemaObsidian,
    secondaryContainer = CinemaSurfaceHighest,
    onSecondaryContainer = TextPrimary,
    tertiary = CinemaEmerald,
    onTertiary = CinemaObsidian,
    background = CinemaObsidian,
    onBackground = TextPrimary,
    surface = CinemaSurface,
    onSurface = TextPrimary,
    surfaceVariant = CinemaSurfaceElevated,
    onSurfaceVariant = TextSecondary,
    surfaceContainerLow = CinemaSurface,
    surfaceContainer = CinemaSurfaceElevated,
    surfaceContainerHigh = CinemaSurfaceHighest,
    outline = CinemaDivider,
    outlineVariant = CinemaDivider,
    error = StreamCrimsonBright,
    onError = Color.White
)

private val StreamPlusShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun StreamPlusTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = StreamPlusColorScheme,
        typography = StreamPlusTypography,
        shapes = StreamPlusShapes,
        content = content
    )
}
