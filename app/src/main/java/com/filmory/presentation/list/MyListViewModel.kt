package com.filmory.presentation.list

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.lifecycle.ViewModel
import com.filmory.data.model.MovieList
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

/**
 * ViewModel para gerenciar as listas de filmes/séries
 * Atualmente usa armazenamento em memória para testes
 */
@HiltViewModel
class MyListViewModel @Inject constructor(
    @ApplicationContext private val context: Context
) : ViewModel() {
    
    private val _lists = MutableStateFlow<List<MovieList>>(emptyList())
    val lists: StateFlow<List<MovieList>> = _lists.asStateFlow()
    
    /**
     * Cria uma nova lista
     */
    fun createList(name: String, description: String, imageUrl: String?) {
        val newList = MovieList(
            name = name,
            description = description,
            imageUrl = imageUrl
        )
        _lists.value = _lists.value + newList
    }
    
    /**
     * Adiciona uma nova lista
     */
    fun addList(list: MovieList) {
        _lists.value = _lists.value + list
    }
    
    /**
     * Remove uma lista
     */
    fun removeList(listId: String) {
        _lists.value = _lists.value.filter { it.id != listId }
    }
    
    /**
     * Atualiza uma lista existente
     */
    fun updateList(list: MovieList) {
        _lists.value = _lists.value.map { 
            if (it.id == list.id) list else it 
        }
    }
    
    /**
     * Compartilha o link da lista
     */
    fun shareList(list: MovieList) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("Link da Lista", list.shareLink)
        clipboard.setPrimaryClip(clip)
        
        // TODO: Mostrar Toast ou Snackbar informando que o link foi copiado
    }
}

