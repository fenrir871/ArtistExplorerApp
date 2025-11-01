package com.example.week7_nomor2.data.repository

import com.example.week7_nomor2.data.api.MusicApiService
import com.example.week7_nomor2.data.dto.AlbumResponse
import com.example.week7_nomor2.data.dto.ArtistsResponse
import com.example.week7_nomor2.data.dto.TracksResponse
import com.example.week7_nomor2.ui.model.AlbumModel
import com.example.week7_nomor2.ui.model.ArtistModel
import com.example.week7_nomor2.ui.model.TrackModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response

class MusicRepository(private val service: MusicApiService) {

    suspend fun searchArtist(query: String): List<ArtistModel>  {
        val response: Response<ArtistsResponse> = service.searchArtist(query)

        if (!response.isSuccessful) {
            throw Exception("Network error: ${response.code()} ${response.message()}")
        }

        val artists = response.body()?.artists ?: throw Exception("Empty artist response")

        return artists.map {
            ArtistModel(
                id = it.idArtist.toIntOrNull() ?: 0,
                name = it.strArtist,
                genre = it.strGenre,
                thumbUrl = it.strArtistThumb,
                shortBiography = it.strBiographyEN
            )
        }
    }

    suspend fun getAlbumsByArtist(artistId: String): List<AlbumModel>  {
        val response: Response<AlbumResponse> = service.getArtistAlbums(artistId)

        if (!response.isSuccessful) {
            throw Exception("Network error: ${response.code()} ${response.message()}")
        }

        val albums = response.body()?.album ?: throw Exception("Empty album response")

       return albums.map {
            AlbumModel(
                id = it.idAlbum,
                title = it.strAlbum,
                artist = it.strArtist,
                description = it.strDescriptionEN.takeIf { d -> d.isNotBlank() } ?: "",
                albumCoverUrl = it.strAlbumThumb ?: "",
                releasyear = it.intYearReleased.toIntOrNull() ?: 0,
                genre = it.strGenre
            )
        }
    }

    suspend fun getTracksByAlbum(albumId: String): List<TrackModel>  {
        val response: Response<TracksResponse> = service.getTracksByAlbum(albumId)

        if (!response.isSuccessful) {
            throw Exception("Network error: ${response.code()} ${response.message()}")
        }

        val tracks = response.body()?.track ?: throw Exception("Empty track response")

        return  tracks.map {
            TrackModel(
                id = it.idTrack ?: "",
                title = it.strTrack ?: "",
                duration = it.intDuration?.toIntOrNull() ?: 0,
                trackurutan = it.intTrackNumber?.toIntOrNull() ?: 0

            )
        }
    }
}