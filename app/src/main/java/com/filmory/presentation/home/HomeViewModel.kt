package com.filmory.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.filmory.data.remote.model.Movie
import com.filmory.data.repository.TMDBRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel para a tela Home
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val tmdbRepository: TMDBRepository
) : ViewModel() {

    private val _recentMovies = MutableStateFlow<List<Movie>>(emptyList())
    val recentMovies: StateFlow<List<Movie>> = _recentMovies.asStateFlow()

    private val _recommendedMovies = MutableStateFlow<List<Movie>>(emptyList())
    val recommendedMovies: StateFlow<List<Movie>> = _recommendedMovies.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadRecentMovies()
        loadRecommendedMovies()
    }

    /**
     * Carrega filmes recém lançados
     */
    private fun loadRecentMovies() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val result = tmdbRepository.getNowPlayingMovies(page = 1)
                result.onSuccess { response ->
                    _recentMovies.value = response.results.take(10)
                }.onFailure { e ->
                    _error.value = "Erro ao carregar filmes: ${e.message}"
                }
            } catch (e: Exception) {
                _error.value = "Erro ao carregar filmes: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Carrega filmes recomendados (por enquanto usa populares)
     */
    private fun loadRecommendedMovies() {
        viewModelScope.launch {
            try {
                val result = tmdbRepository.getPopularMovies(page = 1)
                result.onSuccess { response ->
                    _recommendedMovies.value = response.results.take(10)
                }.onFailure { e ->
                    _error.value = "Erro ao carregar recomendados: ${e.message}"
                }
            } catch (e: Exception) {
                _error.value = "Erro ao carregar recomendados: ${e.message}"
            }
        }
    }

    /**
     * Recarrega os dados
     */
    fun refresh() {
        loadRecentMovies()
        loadRecommendedMovies()
    }
}
