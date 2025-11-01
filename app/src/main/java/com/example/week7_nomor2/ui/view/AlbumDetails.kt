package com.example.week7_nomor2.ui.view

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import coil.compose.AsyncImage
import com.example.week7_nomor2.ui.viewmodel.MusicAppViewModel
import com.example.week7_nomor2.ui.model.AlbumModel
import kotlin.compareTo
import kotlin.times
import kotlin.toString

@Composable
fun AlbumDetails(
    albumId: String,
    viewModel: MusicAppViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val tracks = uiState.tracks

    Log.d("AlbumDetails", "entered AlbumDetails albumId='$albumId' albumsSize=${uiState.albums.size}")

    when {
        uiState.isLoading -> {
            LoadingScreen()
        }
        uiState.error != null -> {
            ErrorScreen(message = uiState.error ?: "Error", onRetry = { /* optionally retry */ })
        }
        else -> {
            val album: AlbumModel? = uiState.albums.find { it.id == albumId } ?: uiState.albums.firstOrNull()

            if (album == null) {
                Log.w("AlbumDetails", "album not found for id='$albumId' and albums list is empty")
                ErrorScreen(message = "Album not found", onRetry = { /* no-op */ })
                return
            }

            LaunchedEffect(album.id) {
                if (!album.id.isNullOrBlank() && tracks.isEmpty()) {
                    viewModel.loadTracksForAlbum(albumId)
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF0F0F0F))
                    .padding(16.dp)
            ) {
                AlbumHeaderOverlay(
                    album = album,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    height = 420.dp
                )

                Surface(modifier = Modifier.fillMaxWidth(), color = Color.Transparent) {
                    Column(modifier = Modifier.padding(horizontal = 4.dp)) {
                        Text(
                            text = "Tracks",
                            color = Color(0xFFe0c07a),
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        if (tracks.isEmpty()) {
                            LazyColumn(modifier = Modifier.fillMaxWidth()) {
                                itemsIndexed((1..5).toList()) { idx, _ ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(text = (idx + 1).toString(), color = Color(0xFFe0c07a), modifier = Modifier.width(28.dp))
                                        Text(text = "Track ${idx + 1}", color = Color(0xFFBDBDBD))
                                        Spacer(modifier = Modifier.weight(1f))
                                        Text(text = "3:30", color = Color(0xFFBDBDBD))
                                    }
                                }
                            }
                        } else {
                            LazyColumn(modifier = Modifier.fillMaxWidth()) {
                                itemsIndexed(tracks) { idx, track ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 8.dp)
                                    ) {
                                        Text(text = (idx + 1).toString(), color = Color(0xFFe0c07a), modifier = Modifier.width(28.dp))
                                        Text(text = track.title.toString(), color = Color(0xFFBDBDBD))
                                    }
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
private fun AlbumHeaderOverlay(
    album: AlbumModel,
    modifier: Modifier = Modifier,
    height: Dp = 420.dp
) {
    val outer = RoundedCornerShape(12.dp)
    val topImageShape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)
    val bottomShape = RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp)

    val imageUrl = album.albumCoverUrl
    val title = album.title.ifBlank { "Album" }
    val year = if (album.releasyear > 0) album.releasyear.toString() else ""
    val genre = album.genre
    val description = album.description

    Box(
        modifier = modifier
            .clip(outer)
            .border(1.dp, Color(0xFF2A2A2A), outer)
            .height(height)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.62f)
                    .clip(topImageShape)
                    .background(Color(0xFF2E2E2E))
            ) {
                if (imageUrl.isNotBlank()) {
                    AsyncImage(
                        model = imageUrl,
                        contentDescription = "$title cover",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color(0x88000000)),
                                startY = (height.value * 0.35f)
                            )
                        )
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.38f)
                    .clip(bottomShape)
                    .background(Color(0xFF131313))
                    .padding(horizontal = 16.dp, vertical = 14.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = title,
                    color = Color(0xFFe0c07a),
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                val subtitle = listOfNotNull(
                    year.takeIf { it.isNotBlank() },
                    genre.takeIf { it.isNotBlank() }
                ).joinToString(" \u2022 ")

                if (subtitle.isNotBlank()) {
                    Text(
                        text = subtitle,
                        color = Color(0xFFBDBDBD),
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                if (description.isNotBlank()) {
                    Text(
                        text = description,
                        color = Color(0xFFBDBDBD),
                        fontSize = 13.sp,
                        lineHeight = 18.sp,
                    )
                }
            }
        }
    }
}