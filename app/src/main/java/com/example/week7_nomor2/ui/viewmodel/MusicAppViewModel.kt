
package com.example.week7_nomor2.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.week7_nomor2.data.container.MusicAppContainer
import com.example.week7_nomor2.data.dto.Album
import com.example.week7_nomor2.data.dto.Artist
import com.example.week7_nomor2.ui.model.AlbumModel
import com.example.week7_nomor2.ui.model.ArtistModel
import com.example.week7_nomor2.ui.model.TrackModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ArtistUiState(
    val artist: ArtistModel? = null,
    val albums: List<AlbumModel> = emptyList(),
    val tracks: List<TrackModel> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class MusicAppViewModel : ViewModel() {

    private val repository = MusicAppContainer().musicRepository

    private val _uiState = MutableStateFlow(ArtistUiState())
    val uiState: StateFlow<ArtistUiState> = _uiState.asStateFlow()

    init {
        search("Sabrina Carpenter")
    }

    fun search(name: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            try {
                val artistList = repository.searchArtist(name)
                val artist = artistList.firstOrNull()

                val albums = if (artist != null) {
                    repository.getAlbumsByArtist(artist.id.toString())
                } else {
                    emptyList()
                }

                _uiState.value = ArtistUiState(
                    artist = artist,
                    albums = albums,
                    tracks = emptyList(),
                    isLoading = false,
                    error = null
                )

            } catch (t: Throwable) {
                _uiState.value = ArtistUiState(
                    artist = null,
                    albums = emptyList(),
                    tracks = emptyList(),
                    isLoading = false,
                    error = t.message ?: "Unknown error"
                )
            }
        }
    }

    fun loadTracksForAlbum(albumId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val tracks = repository.getTracksByAlbum(albumId)
                _uiState.value = _uiState.value.copy(tracks = tracks, isLoading = false, error = null)
            } catch (t: Throwable) {
                _uiState.value = _uiState.value.copy(tracks = emptyList(), isLoading = false, error = t.message ?: "Failed loading tracks")
            }
        }
    }

    private fun mapArtist(dto: Artist): ArtistModel {
        val id = dto.idArtist.toIntOrNull() ?: 0
        val name = dto.strArtist.ifBlank { "Unknown Artist" }
        val genre = dto.strGenre.ifBlank { "Unknown" }
        val thumb = dto.strArtistThumb.ifBlank { "" }
        val bio = dto.strBiographyEN.takeIf { it.isNotBlank() } ?: ""
        return ArtistModel(
            id = id,
            name = name,
            genre = genre,
            thumbUrl = thumb,
            shortBiography = bio
        )
    }

    private fun mapAlbum(dto: Album): AlbumModel {
        val year = dto.intYearReleased.toIntOrNull() ?: 0
        val cover = dto.strAlbumThumb.ifBlank { "" }
        val title = dto.strAlbum.ifBlank { dto.strAlbumStripped.ifBlank { "Unknown Album" } }
        val artist = dto.strArtist.ifBlank { "" }
        val desc = (dto.strDescriptionEN ?: "").toString()
        val genre = dto.strGenre.ifBlank { "" }

        return AlbumModel(
            id = dto.idAlbum,
            title = title,
            artist = artist,
            description = desc,
            albumCoverUrl = cover,
            releasyear = year,
            genre = genre
        )
    }
}
