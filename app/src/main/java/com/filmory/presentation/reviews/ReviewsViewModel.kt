package com.filmory.presentation.reviews

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

/**
 * ViewModel para tela de Análises
 */
@HiltViewModel
class ReviewsViewModel @Inject constructor() : ViewModel() {
    
    private val _reviews = MutableStateFlow<List<Review>>(emptyList())
    val reviews: StateFlow<List<Review>> = _reviews.asStateFlow()
    
    fun addReview(review: Review) {
        _reviews.value = _reviews.value + review
    }
    
    fun removeReview(reviewId: String) {
        _reviews.value = _reviews.value.filter { it.id != reviewId }
    }
}
