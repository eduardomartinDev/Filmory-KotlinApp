package com.filmory.presentation.discover

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.filmory.data.remote.model.CastMember
import com.filmory.data.remote.model.Movie
import com.filmory.data.remote.model.MovieDetails
import com.filmory.data.remote.model.TVShow
import com.filmory.data.repository.TMDBRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Classe unificada para filmes e séries
 */
data class MediaItem(
    val id: Int,
    val title: String,
    val posterPath: String?,
    val backdropPath: String?,
    val releaseDate: String?,
    val voteAverage: Float,
    val overview: String?,
    val mediaType: String // "movie" ou "tv"
) {
    fun getPosterUrl(size: String = "w500"): String? {
        return posterPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }
    
    fun getBackdropUrl(size: String = "w1280"): String? {
        return backdropPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }
    
    fun getReleaseYear(): String? {
        return releaseDate?.split("-")?.firstOrNull()
    }
    
    companion object {
        fun fromMovie(movie: Movie): MediaItem {
            return MediaItem(
                id = movie.id,
                title = movie.title,
                posterPath = movie.posterPath,
                backdropPath = movie.backdropPath,
                releaseDate = movie.releaseDate,
                voteAverage = movie.voteAverage,
                overview = movie.overview,
                mediaType = "movie"
            )
        }
        
        fun fromTVShow(tvShow: TVShow): MediaItem {
            return MediaItem(
                id = tvShow.id,
                title = tvShow.name,
                posterPath = tvShow.posterPath,
                backdropPath = tvShow.backdropPath,
                releaseDate = tvShow.firstAirDate,
                voteAverage = tvShow.voteAverage,
                overview = tvShow.overview,
                mediaType = "tv"
            )
        }
    }
}

/**
 * ViewModel para tela de Descobrir
 */
@HiltViewModel
class DiscoverViewModel @Inject constructor(
    private val tmdbRepository: TMDBRepository
) : ViewModel() {

    private val _searchResults = MutableStateFlow<List<MediaItem>>(emptyList())
    val searchResults: StateFlow<List<MediaItem>> = _searchResults.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching.asStateFlow()

    private val _selectedMovie = MutableStateFlow<MediaItem?>(null)
    val selectedMovie: StateFlow<MediaItem?> = _selectedMovie.asStateFlow()

    private val _movieDetails = MutableStateFlow<MovieDetails?>(null)
    val movieDetails: StateFlow<MovieDetails?> = _movieDetails.asStateFlow()

    private val _movieCast = MutableStateFlow<List<CastMember>>(emptyList())
    val movieCast: StateFlow<List<CastMember>> = _movieCast.asStateFlow()

    private val _movieDirector = MutableStateFlow<String?>(null)
    val movieDirector: StateFlow<String?> = _movieDirector.asStateFlow()

    private var searchJob: Job? = null

    /**
     * Busca filmes e séries com debounce
     */
    fun searchMedia(query: String) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(500) // Debounce de 500ms
            _isSearching.value = true

            try {
                // Busca filmes e séries em paralelo
                val moviesResult = tmdbRepository.searchMovies(query, page = 1)
                val tvShowsResult = tmdbRepository.searchTVShows(query, page = 1)
                
                val movies = moviesResult.getOrNull()?.results?.map { MediaItem.fromMovie(it) } ?: emptyList()
                val tvShows = tvShowsResult.getOrNull()?.results?.map { MediaItem.fromTVShow(it) } ?: emptyList()
                
                // Combina e ordena por popularidade
                _searchResults.value = (movies + tvShows).sortedByDescending { it.voteAverage }
            } catch (e: Exception) {
                _searchResults.value = emptyList()
            } finally {
                _isSearching.value = false
            }
        }
    }

    /**
     * Limpa os resultados da busca
     */
    fun clearSearch() {
        searchJob?.cancel()
        _searchResults.value = emptyList()
        _isSearching.value = false
    }

    /**
     * Seleciona um filme/série para ver detalhes
     */
    fun selectMovie(media: MediaItem) {
        _selectedMovie.value = media
        if (media.mediaType == "movie") {
            loadMovieDetails(media.id)
            loadMovieCredits(media.id)
        }
        // TODO: Implementar detalhes de séries se necessário
    }

    /**
     * Carrega detalhes completos do filme
     */
    private fun loadMovieDetails(movieId: Int) {
        viewModelScope.launch {
            try {
                val result = tmdbRepository.getMovieDetails(movieId)
                result.onSuccess { details ->
                    _movieDetails.value = details
                }
            } catch (e: Exception) {
                // Ignora erros
            }
        }
    }

    /**
     * Carrega créditos do filme (elenco e diretor)
     */
    private fun loadMovieCredits(movieId: Int) {
        viewModelScope.launch {
            try {
                val result = tmdbRepository.getMovieCredits(movieId)
                result.onSuccess { credits ->
                    _movieCast.value = credits.cast.take(10) // Primeiros 10 atores
                    _movieDirector.value = credits.getDirector()?.name
                }
            } catch (e: Exception) {
                // Ignora erros
            }
        }
    }

    /**
     * Limpa a seleção
     */
    fun clearSelection() {
        viewModelScope.launch {
            try {
                _selectedMovie.value = null
                _movieDetails.value = null
                _movieCast.value = emptyList()
                _movieDirector.value = null
            } catch (e: Exception) {
                // Ignora erros na limpeza
            }
        }
    }
}
