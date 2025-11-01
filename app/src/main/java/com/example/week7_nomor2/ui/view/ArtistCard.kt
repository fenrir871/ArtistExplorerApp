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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.week7_nomor2.ui.model.ArtistModel

@Composable
fun ArtistCard(
    artist: ArtistModel,
    modifier: Modifier = Modifier,
    height: Dp = 320.dp,
    onClick: (() -> Unit)? = null
) {
    val outerShape = RoundedCornerShape(12.dp)
    val innerShape = RoundedCornerShape(10.dp)
    val isPreview = LocalInspectionMode.current

    val imageUrl = artist.thumbUrl?.takeIf { it.isNotBlank() }

    Surface(
        modifier = modifier
            .clip(outerShape)
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
            .border(width = 1.dp, color = Color(0xFF2A2A2A), shape = outerShape),
        color = Color.Transparent,
        shape = outerShape
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .clip(innerShape)
        ) {
            if (!imageUrl.isNullOrBlank() && !isPreview) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = artist.name ?: "",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF2E2E2E)),
                    contentAlignment = Alignment.Center
                ) {
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color(0xAA000000)),
                            startY = (height.value * 0.45f)
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 16.dp, bottom = 16.dp)
            ) {
                Text(
                    text = artist.name ?: "",
                    color = Color(0xFFe0c07a),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = artist.genre ?: "",
                    color = Color(0xFFBDBDBD),
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F0F0F)
@Composable
private fun ArtistCardPreview() {
    val sample = ArtistModel(
        id = 1,
        name = "Sabrina Carpenter",
        genre = "Indie",
        thumbUrl = "https://images.unsplash.com/photo-1544005313-94ddf0286df2",
        shortBiography = "Sabrina Annlynn Carpenter is an American singer and actress.")
    ArtistCard(artist = sample, modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)
    )
}