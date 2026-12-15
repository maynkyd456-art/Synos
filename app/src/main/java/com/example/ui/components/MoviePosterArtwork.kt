package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.MovieEntity
import com.example.ui.theme.BebasNeueFamily
import com.example.ui.theme.CinemaEmerald
import com.example.ui.theme.CinemaGold
import com.example.ui.theme.CinemaObsidian
import com.example.ui.theme.StreamCrimson

@Composable
fun MoviePosterArtwork(
    movie: MovieEntity,
    modifier: Modifier = Modifier,
    showOverlayTitle: Boolean = true,
    showBadges: Boolean = true
) {
    val drawableId = when (movie.posterKey) {
        "avengers_doomsday" -> R.drawable.img_avengers_doomsday
        "godzilla_minus_zero" -> R.drawable.img_godzilla_minus_zero
        "jumanji_open_world" -> R.drawable.img_jumanji_open_world
        "bharat_samudra" -> R.drawable.img_bharat_samudra
        else -> null
    }
    val accent = Color(movie.accentHex)

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(CinemaObsidian)
    ) {
        if (drawableId != null) {
            Image(
                painter = painterResource(id = drawableId),
                contentDescription = movie.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.15f),
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.88f)
                            )
                        )
                    )
            )
        } else {
            // Bespoke procedural cinematic poster artwork for the 1,000-movie catalog
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                accent.copy(alpha = 0.45f),
                                Color(0xFF14141F),
                                Color(0xFF09090D)
                            ),
                            start = Offset.Zero,
                            end = Offset(400f, 650f)
                        )
                    )
            )
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(accent.copy(alpha = 0.42f), Color.Transparent),
                        center = Offset(size.width * 0.78f, size.height * 0.24f),
                        radius = size.width * 0.7f
                    ),
                    radius = size.width * 0.7f,
                    center = Offset(size.width * 0.78f, size.height * 0.24f)
                )
                drawLine(
                    color = accent.copy(alpha = 0.22f),
                    start = Offset(0f, size.height * 0.65f),
                    end = Offset(size.width, size.height * 0.48f),
                    strokeWidth = 2.5f
                )
                drawLine(
                    color = Color.White.copy(alpha = 0.08f),
                    start = Offset(size.width * 0.12f, 0f),
                    end = Offset(size.width * 0.12f, size.height),
                    strokeWidth = 1.5f
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.78f)
                            )
                        )
                    )
            )
        }

        if (showBadges) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Surface(
                    color = StreamCrimson,
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = "S+",
                        fontFamily = BebasNeueFamily,
                        fontSize = 11.sp,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                    )
                }

                when {
                    movie.isComingSoon -> {
                        Surface(
                            color = CinemaGold,
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.HourglassTop,
                                    contentDescription = null,
                                    tint = CinemaObsidian,
                                    modifier = Modifier.size(10.dp)
                                )
                                Text(
                                    text = "DEC 31",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 9.sp
                                    ),
                                    color = CinemaObsidian
                                )
                            }
                        }
                    }
                    movie.downloadState == MovieEntity.DOWNLOAD_COMPLETED -> {
                        Surface(
                            color = CinemaEmerald,
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.DownloadDone,
                                contentDescription = "Downloaded",
                                tint = CinemaObsidian,
                                modifier = Modifier
                                    .padding(3.dp)
                                    .size(12.dp)
                            )
                        }
                    }
                    movie.releaseYear == 2026 -> {
                        Surface(
                            color = Color.Black.copy(alpha = 0.75f),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = "2026",
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                                color = CinemaGold,
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }
        }

        if (showOverlayTitle) {
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp)
            ) {
                Text(
                    text = movie.genre.uppercase(),
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                    color = accent.copy(alpha = 0.95f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(1.dp))
                Text(
                    text = movie.title,
                    fontFamily = BebasNeueFamily,
                    fontSize = 16.sp,
                    lineHeight = 17.sp,
                    color = Color.White,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
