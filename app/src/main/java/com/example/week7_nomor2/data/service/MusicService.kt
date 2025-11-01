// kotlin
package com.example.week7_nomor2.data.api

import com.example.week7_nomor2.data.dto.AlbumResponse
import com.example.week7_nomor2.data.dto.ArtistsResponse
import com.example.week7_nomor2.data.dto.TracksResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface MusicApiService {
    @GET("search.php")
    suspend fun searchArtist(@Query("s") query: String): Response<ArtistsResponse>

    @GET("album.php")
    suspend fun getArtistAlbums(@Query("i") artistId: String): Response<AlbumResponse>

    @GET("track.php")
    suspend fun getTracksByAlbum(@Query("m") albumId: String): Response<TracksResponse>
}
