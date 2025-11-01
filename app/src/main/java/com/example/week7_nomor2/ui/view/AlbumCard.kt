package com.example.week7_nomor2.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.week7_nomor2.ui.model.AlbumModel

@Composable
fun AlbumCard(
    album: AlbumModel,
    modifier: Modifier = Modifier,
    height: Dp = 220.dp,
    onClick: (() -> Unit)? = null
) {
    val outerShape = RoundedCornerShape(12.dp)
    val topImageShape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)
    val bottomShape = RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp)

    val imageUrl = album.albumCoverUrl
    val title = album.title.ifBlank { "Album" }
    val year = if (album.releasyear > 0) album.releasyear.toString() else ""
    val genre = album.genre

    Surface(
        modifier = modifier
            .clip(outerShape)
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
            .border(1.dp, Color(0xFF2A2A2A), outerShape),
        color = Color.Transparent,
        shape = outerShape
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.68f)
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
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.32f)
                    .clip(bottomShape)
                    .background(Color(0xFF131313))
                    .padding(horizontal = 12.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = title,
                    color = Color(0xFFe0c07a),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                val subtitle = listOfNotNull(
                    year.takeIf { it.isNotBlank() },
                    genre.takeIf { it.isNotBlank() }
                ).joinToString(" \u2022 ")

                Text(
                    text = subtitle,
                    color = Color(0xFFBDBDBD),
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F0F0F)
@Composable
private fun AlbumCardPreview() {
    val sample = AlbumModel(
        id = "",
        title = "Sob Rock",
        artist = "John Mayer",
        description = "Sample description",
        albumCoverUrl = "https://images.unsplash.com/photo-1511671782779-c97d3d27a1d4",
        releasyear = 2021,
        genre = "Indie"
    )

    AlbumCard(
        album = sample,
        modifier = Modifier
            .width(180.dp)
            .padding(8.dp)
    )
}
