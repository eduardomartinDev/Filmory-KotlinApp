package com.filmory.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.filmory.data.model.MediaSuggestion
import com.filmory.data.model.MediaType
import com.filmory.data.repository.TMDBRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel para adicionar entrada de filme/série assistida
 */
@HiltViewModel
class AddWatchedEntryViewModel @Inject constructor(
    private val tmdbRepository: TMDBRepository
) : ViewModel() {

    private val _suggestions = MutableStateFlow<List<MediaSuggestion>>(emptyList())
    val suggestions: StateFlow<List<MediaSuggestion>> = _suggestions.asStateFlow()

    /**
     * Buscar filmes ou séries na API TMDB
     */
    fun searchMedia(query: String, mediaType: MediaType) {
        viewModelScope.launch {
            try {
                when (mediaType) {
                    MediaType.MOVIE -> searchMovies(query)
                    MediaType.TV_SHOW -> searchTVShows(query)
                }
            } catch (e: Exception) {
                // Log erro
                _suggestions.value = emptyList()
            }
        }
    }

    private suspend fun searchMovies(query: String) {
        val result = tmdbRepository.searchMovies(query, page = 1)
        result.onSuccess { response ->
            _suggestions.value = response.results.map { movie ->
                MediaSuggestion(
                    id = movie.id,
                    title = movie.title,
                    type = MediaType.MOVIE,
                    year = movie.getReleaseYear(),
                    genre = null, // Genres precisam ser buscados separadamente
                    duration = null, // Runtime precisa de detalhes do filme
                    posterUrl = movie.posterPath?.let { "https://image.tmdb.org/t/p/w200$it" }
                )
            }
        }.onFailure {
            _suggestions.value = emptyList()
        }
    }

    private suspend fun searchTVShows(query: String) {
        val result = tmdbRepository.searchTVShows(query, page = 1)
        result.onSuccess { response ->
            _suggestions.value = response.results.map { show ->
                MediaSuggestion(
                    id = show.id,
                    title = show.name,
                    type = MediaType.TV_SHOW,
                    year = show.getFirstAirYear(),
                    genre = null, // Genres precisam ser buscados separadamente
                    duration = null, // Séries não têm duração total
                    posterUrl = show.posterPath?.let { "https://image.tmdb.org/t/p/w200$it" }
                )
            }
        }.onFailure {
            _suggestions.value = emptyList()
        }
    }

    /**
     * Limpar sugestões
     */
    fun clearSuggestions() {
        _suggestions.value = emptyList()
    }

    /**
     * Adicionar entrada à lista
     * TODO: Implementar salvamento no backend/database
     */
    fun addEntry(
        listId: String,
        title: String,
        mediaType: MediaType,
        genre: String?,
        duration: Int?,
        posterUrl: String?,
        mediaId: Int?,
        notes: String?
    ) {
        viewModelScope.launch {
            // Aqui você irá implementar o salvamento
            // Por enquanto, apenas log
            println("Adicionando entrada: $title à lista $listId")
        }
    }
}
