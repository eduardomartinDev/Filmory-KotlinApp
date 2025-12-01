package com.filmory.presentation.draw

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.filmory.data.model.MediaSuggestion
import com.filmory.data.model.MediaType
import com.filmory.data.remote.model.Genre
import com.filmory.data.repository.TMDBRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel para tela unificada de sorteio
 */
@HiltViewModel
class DrawViewModel @Inject constructor(
    private val tmdbRepository: TMDBRepository
) : ViewModel() {

    private val _genres = MutableStateFlow<List<Genre>>(emptyList())
    val genres: StateFlow<List<Genre>> = _genres.asStateFlow()

    private val _drawnMedia = MutableStateFlow<MediaSuggestion?>(null)
    val drawnMedia: StateFlow<MediaSuggestion?> = _drawnMedia.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    /**
     * Carregar gêneros
     */
    fun loadGenres(mediaType: MediaType) {
        viewModelScope.launch {
            try {
                val result = when (mediaType) {
                    MediaType.MOVIE -> tmdbRepository.getMovieGenres()
                    MediaType.TV_SHOW -> tmdbRepository.getTVGenres()
                }
                
                result.onSuccess { genreList ->
                    _genres.value = genreList
                }.onFailure {
                    _error.value = "Erro ao carregar gêneros"
                }
            } catch (e: Exception) {
                _error.value = "Erro ao carregar gêneros: ${e.message}"
            }
        }
    }

    /**
     * Sortear filme ou série
     */
    fun drawMedia(
        mediaType: MediaType,
        genreIds: List<Int>? = null,
        year: Int? = null,
        durationRange: IntRange? = null,
        originCountry: String? = null,
        voteAverageMin: Double? = null
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            try {
                when (mediaType) {
                    MediaType.MOVIE -> {
                        val result = tmdbRepository.getRandomMovie(
                            genreIds = genreIds,
                            year = year,
                            runtimeMin = durationRange?.first,
                            runtimeMax = durationRange?.last,
                            originCountry = originCountry,
                            voteAverageMin = voteAverageMin
                        )
                        
                        result.onSuccess { movie ->
                            if (movie != null) {
                                _drawnMedia.value = MediaSuggestion(
                                    id = movie.id,
                                    title = movie.title,
                                    type = MediaType.MOVIE,
                                    year = movie.getReleaseYear(),
                                    genre = _genres.value.find { it.id == movie.genreIds.firstOrNull() }?.name,
                                    duration = null,
                                    posterUrl = movie.getPosterUrl()
                                )
                            } else {
                                _error.value = "Nenhum filme encontrado com esses filtros"
                            }
                        }.onFailure { e ->
                            _error.value = "Erro ao sortear filme: ${e.message}"
                        }
                    }
                    MediaType.TV_SHOW -> {
                        val result = tmdbRepository.getRandomTVShow(
                            genreIds = genreIds,
                            year = year,
                            originCountry = originCountry,
                            voteAverageMin = voteAverageMin
                        )
                        
                        result.onSuccess { tvShow ->
                            if (tvShow != null) {
                                _drawnMedia.value = MediaSuggestion(
                                    id = tvShow.id,
                                    title = tvShow.name,
                                    type = MediaType.TV_SHOW,
                                    year = tvShow.getFirstAirYear(),
                                    genre = _genres.value.find { it.id == tvShow.genreIds.firstOrNull() }?.name,
                                    duration = null,
                                    posterUrl = tvShow.getPosterUrl()
                                )
                            } else {
                                _error.value = "Nenhuma série encontrada com esses filtros"
                            }
                        }.onFailure { e ->
                            _error.value = "Erro ao sortear série: ${e.message}"
                        }
                    }
                }
            } catch (e: Exception) {
                _error.value = "Erro ao sortear: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Limpar resultado
     */
    fun clearDrawn() {
        _drawnMedia.value = null
        _error.value = null
    }
}
