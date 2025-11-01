package com.example.week7_nomor2.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.tooling.preview.Preview
import com.example.week7_nomor2.ui.viewmodel.MusicAppViewModel

@Composable
fun AppMusicView(
    viewModel: MusicAppViewModel = viewModel(),
    onAlbumClick: (String, String) -> Unit = { _, _ -> }
) {
    val uiState by viewModel.uiState.collectAsState()

    when {
        uiState.isLoading -> {
            LoadingScreen()
        }
        uiState.error != null -> {
            ErrorScreen(
                message = uiState.error ?: "Error",
                onRetry = { viewModel.search("Sabrina Carpenter") }
            )
        }
        else -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF0F0F0F))
                    .padding(16.dp)
            ) {
                uiState.artist?.let { artist ->
                    ArtistCard(
                        artist = artist,
                        modifier = Modifier
                            .fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Text(text = "Albums", color = Color(0xFFe0c07a))
                Spacer(modifier = Modifier.height(8.dp))

                if (uiState.albums.isEmpty()) {
                    Text(
                        text = "No albums found.",
                        color = Color(0xFFBDBDBD),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                } else {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier
                            .fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(uiState.albums) { album ->
                            AlbumCard(
                                album = album,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 4.dp),
                                height = 220.dp,
                                onClick = { onAlbumClick(album.id, album.title.ifBlank { "Album" }) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true, backgroundColor = 0xFF0F0F0F)
fun AppMusicViewPreview() {
    AppMusicView()
}
