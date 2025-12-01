package com.filmory.presentation.favorites

import androidx.lifecycle.ViewModel
import com.filmory.data.remote.model.Movie
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

/**
 * Repositório singleton para gerenciar favoritos
 */
object FavoritesRepository {
    private val _favoritesState = MutableStateFlow<List<Movie>>(emptyList())
    val favorites: StateFlow<List<Movie>> = _favoritesState.asStateFlow()

    fun addFavorite(movie: Movie) {
        val currentFavorites = _favoritesState.value.toMutableList()
        if (!currentFavorites.any { it.id == movie.id }) {
            currentFavorites.add(movie)
            _favoritesState.value = currentFavorites
        }
    }

    fun removeFavorite(movieId: Int) {
        val currentFavorites = _favoritesState.value.toMutableList()
        currentFavorites.removeAll { it.id == movieId }
        _favoritesState.value = currentFavorites
    }

    fun isFavorite(movieId: Int): Boolean {
        return _favoritesState.value.any { it.id == movieId }
    }

    fun toggleFavorite(movie: Movie) {
        if (isFavorite(movie.id)) {
            removeFavorite(movie.id)
        } else {
            addFavorite(movie)
        }
    }
}

/**
 * ViewModel para gerenciar favoritos
 * Delega operações para o FavoritesRepository
 */
@HiltViewModel
class FavoritesViewModel @Inject constructor() : ViewModel() {

    val favorites: StateFlow<List<Movie>> = FavoritesRepository.favorites

    fun addFavorite(movie: Movie) = FavoritesRepository.addFavorite(movie)

    fun removeFavorite(movieId: Int) = FavoritesRepository.removeFavorite(movieId)

    fun isFavorite(movieId: Int): Boolean = FavoritesRepository.isFavorite(movieId)

    fun toggleFavorite(movie: Movie) = FavoritesRepository.toggleFavorite(movie)
}
