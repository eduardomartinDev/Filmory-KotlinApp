package com.filmory.presentation.calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.filmory.data.repository.TMDBRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.YearMonth
import javax.inject.Inject

/**
 * ViewModel para a tela de calendário
 * Gerencia:
 * - Navegação entre meses
 * - Seleção de datas
 * - Tarefas do usuário
 * - Lançamentos de filmes/séries do TMDB
 */
@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val tmdbRepository: TMDBRepository
) : ViewModel() {

    private val _currentMonth = MutableStateFlow(YearMonth.now())
    val currentMonth: StateFlow<YearMonth> = _currentMonth.asStateFlow()

    private val _selectedDate = MutableStateFlow<LocalDate?>(LocalDate.now())
    val selectedDate: StateFlow<LocalDate?> = _selectedDate.asStateFlow()

    private val _userTasks = MutableStateFlow<Map<LocalDate, List<UserTask>>>(emptyMap())
    
    private val _tasksForSelectedDate = MutableStateFlow<List<UserTask>>(emptyList())
    val tasksForSelectedDate: StateFlow<List<UserTask>> = _tasksForSelectedDate.asStateFlow()

    private val _monthReleases = MutableStateFlow<Map<LocalDate, List<MediaRelease>>>(emptyMap())
    val monthReleases: StateFlow<Map<LocalDate, List<MediaRelease>>> = _monthReleases.asStateFlow()

    private val _releasesForSelectedDate = MutableStateFlow<List<MediaRelease>>(emptyList())
    val releasesForSelectedDate: StateFlow<List<MediaRelease>> = _releasesForSelectedDate.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        selectDate(LocalDate.now())
        loadReleasesForMonth(YearMonth.now())
    }

    /**
     * Navega para o mês anterior
     */
    fun navigateToPreviousMonth() {
        _currentMonth.value = _currentMonth.value.minusMonths(1)
        loadReleasesForMonth(_currentMonth.value)
    }

    /**
     * Navega para o próximo mês
     */
    fun navigateToNextMonth() {
        _currentMonth.value = _currentMonth.value.plusMonths(1)
        loadReleasesForMonth(_currentMonth.value)
    }

    /**
     * Seleciona uma data e carrega suas atividades
     */
    fun selectDate(date: LocalDate) {
        _selectedDate.value = date
        loadTasksForDate(date)
        loadReleasesForDate(date)
    }

    /**
     * Carrega tarefas do usuário para uma data
     */
    private fun loadTasksForDate(date: LocalDate) {
        val tasks = _userTasks.value[date] ?: emptyList()
        _tasksForSelectedDate.value = tasks
    }

    /**
     * Carrega lançamentos do TMDB para uma data
     * Busca filmes e séries lançados nesta data usando os dados de release_date/first_air_date
     */
    private fun loadReleasesForDate(date: LocalDate) {
        val releases = _monthReleases.value[date] ?: emptyList()
        _releasesForSelectedDate.value = releases
    }

    /**
     * Carrega todos os lançamentos do mês do TMDB
     * Busca filmes recém lançados e séries no ar, organizando por data
     */
    private fun loadReleasesForMonth(yearMonth: YearMonth) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val releasesMap = mutableMapOf<LocalDate, MutableList<MediaRelease>>()
                
                // Busca filmes recém lançados (várias páginas para cobrir o mês)
                for (page in 1..3) {
                    val moviesResult = tmdbRepository.getNowPlayingMovies(page = page)
                    moviesResult.onSuccess { response ->
                        response.results.forEach { movie ->
                            movie.releaseDate?.let { releaseDate ->
                                try {
                                    val movieDate = LocalDate.parse(releaseDate)
                                    // Verifica se está no mês atual
                                    if (movieDate.year == yearMonth.year && movieDate.monthValue == yearMonth.monthValue) {
                                        val release = MediaRelease(
                                            id = movie.id,
                                            date = movieDate,
                                            title = movie.title,
                                            type = "movie",
                                            details = "Lançamento de filme"
                                        )
                                        releasesMap.getOrPut(movieDate) { mutableListOf() }.add(release)
                                    }
                                } catch (e: Exception) {
                                    // Ignora datas inválidas
                                }
                            }
                        }
                    }
                }
                
                // Busca séries no ar (várias páginas)
                for (page in 1..3) {
                    val tvResult = tmdbRepository.getOnTheAirTVShows(page = page)
                    tvResult.onSuccess { response ->
                        response.results.forEach { tv ->
                            tv.firstAirDate?.let { airDate ->
                                try {
                                    val tvDate = LocalDate.parse(airDate)
                                    // Verifica se está no mês atual
                                    if (tvDate.year == yearMonth.year && tvDate.monthValue == yearMonth.monthValue) {
                                        val release = MediaRelease(
                                            id = tv.id,
                                            date = tvDate,
                                            title = tv.name,
                                            type = "tv",
                                            details = "Novo episódio"
                                        )
                                        releasesMap.getOrPut(tvDate) { mutableListOf() }.add(release)
                                    }
                                } catch (e: Exception) {
                                    // Ignora datas inválidas
                                }
                            }
                        }
                    }
                }
                
                _monthReleases.value = releasesMap
                
                // Atualiza a data selecionada se ainda estiver no mesmo mês
                _selectedDate.value?.let { selected ->
                    if (selected.year == yearMonth.year && selected.monthValue == yearMonth.monthValue) {
                        loadReleasesForDate(selected)
                    }
                }
            } catch (e: Exception) {
                _monthReleases.value = emptyMap()
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Adiciona uma tarefa do usuário
     */
    fun addTask(title: String, description: String, time: String?) {
        val date = _selectedDate.value ?: return
        
        val task = UserTask(
            id = System.currentTimeMillis().toString(),
            date = date,
            title = title,
            description = description,
            time = time
        )

        val currentTasks = _userTasks.value[date]?.toMutableList() ?: mutableListOf()
        currentTasks.add(task)
        
        _userTasks.value = _userTasks.value.toMutableMap().apply {
            put(date, currentTasks)
        }

        loadTasksForDate(date)
    }

    /**
     * Remove uma tarefa do usuário
     */
    fun deleteTask(taskId: String) {
        val date = _selectedDate.value ?: return
        
        val currentTasks = _userTasks.value[date]?.toMutableList() ?: return
        currentTasks.removeAll { it.id == taskId }
        
        _userTasks.value = _userTasks.value.toMutableMap().apply {
            put(date, currentTasks)
        }

        loadTasksForDate(date)
    }
}

/**
 * Modelo de tarefa do usuário
 */
data class UserTask(
    val id: String,
    val date: LocalDate,
    val title: String,
    val description: String,
    val time: String? = null
)

/**
 * Modelo de lançamento de mídia do TMDB
 */
data class MediaRelease(
    val id: Int,
    val date: LocalDate,
    val title: String,
    val type: String, // "movie" ou "tv"
    val details: String = ""
)
