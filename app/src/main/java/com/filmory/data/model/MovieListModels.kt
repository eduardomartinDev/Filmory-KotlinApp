package com.filmory.data.model

import java.util.UUID

/**
 * Modelo de Lista de Filmes/Séries
 */
data class MovieList(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val description: String = "",
    val imageUrl: String? = null,
    val shareLink: String = "https://Filmory.com/list/${UUID.randomUUID()}",
    val creatorId: String = "local",
    val creatorName: String = "Você",
    val participants: List<Participant> = emptyList(),
    val entries: List<WatchedEntry> = emptyList(),
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) {
    fun getLeaderboard(): List<Pair<Participant, Int>> {
        val scores = mutableMapOf<String, Int>()
        
        // Contabilizar pontos de cada participante
        entries.forEach { entry ->
            scores[entry.userId] = scores.getOrDefault(entry.userId, 0) + 1
        }
        
        // Ordenar por pontuação
        return participants
            .map { participant ->
                participant to scores.getOrDefault(participant.userId, 0)
            }
            .sortedByDescending { it.second }
    }
    
    fun getWeeklyLeaderboard(): List<Pair<Participant, Int>> {
        val weekAgo = System.currentTimeMillis() - (7 * 24 * 60 * 60 * 1000)
        val weeklyEntries = entries.filter { it.watchedAt >= weekAgo }
        
        val scores = mutableMapOf<String, Int>()
        weeklyEntries.forEach { entry ->
            scores[entry.userId] = scores.getOrDefault(entry.userId, 0) + 1
        }
        
        return participants
            .map { participant ->
                participant to scores.getOrDefault(participant.userId, 0)
            }
            .sortedByDescending { it.second }
    }
    
    fun getMonthlyLeaderboard(): List<Pair<Participant, Int>> {
        val monthAgo = System.currentTimeMillis() - (30L * 24 * 60 * 60 * 1000)
        val monthlyEntries = entries.filter { it.watchedAt >= monthAgo }
        
        val scores = mutableMapOf<String, Int>()
        monthlyEntries.forEach { entry ->
            scores[entry.userId] = scores.getOrDefault(entry.userId, 0) + 1
        }
        
        return participants
            .map { participant ->
                participant to scores.getOrDefault(participant.userId, 0)
            }
            .sortedByDescending { it.second }
    }
}

/**
 * Participante de uma lista
 */
data class Participant(
    val userId: String,
    val userName: String,
    val avatarUrl: String? = null,
    val joinedAt: Long = System.currentTimeMillis()
)

/**
 * Entrada de filme/série assistida
 */
data class WatchedEntry(
    val id: String = UUID.randomUUID().toString(),
    val userId: String,
    val userName: String,
    val mediaType: MediaType,
    val mediaId: Int? = null, // ID do TMDB (se selecionado da API)
    val title: String,
    val genre: String? = null,
    val duration: Int? = null, // em minutos
    val posterUrl: String? = null,
    val watchedAt: Long = System.currentTimeMillis(),
    val notes: String? = null
)

/**
 * Tipo de mídia
 */
enum class MediaType {
    MOVIE,
    TV_SHOW
}

/**
 * Sugestão de busca da API TMDB
 */
data class MediaSuggestion(
    val id: Int,
    val title: String,
    val type: MediaType,
    val year: String? = null,
    val genre: String? = null,
    val duration: Int? = null,
    val posterUrl: String? = null
)
