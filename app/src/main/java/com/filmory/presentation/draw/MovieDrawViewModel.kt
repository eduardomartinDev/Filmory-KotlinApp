package com.filmory.presentation.draw

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.filmory.data.remote.model.Movie
import com.filmory.data.repository.TMDBRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel para a tela de sorteio de filmes
 * Gerencia o estado e a lógica de sorteio com filtros
 */
class MovieDrawViewModel(
    private val repository: TMDBRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<MovieDrawUiState>(MovieDrawUiState.Idle)
    val uiState: StateFlow<MovieDrawUiState> = _uiState.asStateFlow()

    /**
     * Sorteia um filme aleatório com base nos filtros
     */
    fun drawRandomMovie(
        genreIds: List<Int>? = null,
        year: Int? = null,
        durationMin: Int? = null,
        durationMax: Int? = null
    ) {
        viewModelScope.launch {
            _uiState.value = MovieDrawUiState.Loading

            val result = repository.getRandomMovie(
                genreIds = genreIds,
                year = year,
                runtimeMin = durationMin,
                runtimeMax = durationMax
            )

            _uiState.value = when {
                result.isSuccess -> {
                    val movie = result.getOrNull()
                    if (movie != null) {
                        MovieDrawUiState.Success(movie)
                    } else {
                        MovieDrawUiState.Error("Nenhum filme encontrado com esses filtros. Tente outros critérios.")
                    }
                }
                else -> {
                    MovieDrawUiState.Error(
                        result.exceptionOrNull()?.message ?: "Erro ao buscar filme"
                    )
                }
            }
        }
    }

    /**
     * Reseta o estado para idle
     */
    fun resetState() {
        _uiState.value = MovieDrawUiState.Idle
    }
}

/**
 * Estados possíveis da tela de sorteio de filmes
 */
sealed class MovieDrawUiState {
    data object Idle : MovieDrawUiState()
    data object Loading : MovieDrawUiState()
    data class Success(val movie: Movie) : MovieDrawUiState()
    data class Error(val message: String) : MovieDrawUiState()
}
