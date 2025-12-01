package com.filmory.data.repository

import com.filmory.data.remote.api.TMDBApi
import com.filmory.data.remote.model.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository para gerenciar dados do TMDB
 * Implementa a camada de dados da Clean Architecture
 */
@Singleton
class TMDBRepository @Inject constructor(
    private val api: TMDBApi
) {

    // ========== FILMES ==========

    /**
     * Busca filmes populares
     */
    suspend fun getPopularMovies(page: Int = 1): Result<TMDBListResponse<Movie>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getPopularMovies(page)
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Busca filmes com melhor avaliação
     */
    suspend fun getTopRatedMovies(page: Int = 1): Result<TMDBListResponse<Movie>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getTopRatedMovies(page)
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Busca filmes recém lançados
     */
    suspend fun getNowPlayingMovies(page: Int = 1): Result<TMDBListResponse<Movie>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getNowPlayingMovies(page)
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Busca filmes por gênero com filtros
     */
    suspend fun discoverMovies(
        page: Int = 1,
        genreIds: List<Int>? = null,
        year: Int? = null,
        runtimeMin: Int? = null,
        runtimeMax: Int? = null,
        originCountry: String? = null,
        voteAverageMin: Double? = null
    ): Result<TMDBListResponse<Movie>> {
        return withContext(Dispatchers.IO) {
            try {
                val genreIdsString = genreIds?.joinToString(",")
                val response = api.discoverMovies(
                    page = page,
                    genreIds = genreIdsString,
                    year = year,
                    runtimeMin = runtimeMin,
                    runtimeMax = runtimeMax,
                    originCountry = originCountry,
                    voteAverageMin = voteAverageMin
                )
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Busca um filme aleatório com base em filtros
     * Útil para a funcionalidade de sorteio
     */
    suspend fun getRandomMovie(
        genreIds: List<Int>? = null,
        year: Int? = null,
        runtimeMin: Int? = null,
        runtimeMax: Int? = null,
        originCountry: String? = null,
        voteAverageMin: Double? = null
    ): Result<Movie?> {
        return withContext(Dispatchers.IO) {
            try {
                val randomPage = (1..5).random() // Busca em uma das 5 primeiras páginas
                val response = discoverMovies(
                    page = randomPage,
                    genreIds = genreIds,
                    year = year,
                    runtimeMin = runtimeMin,
                    runtimeMax = runtimeMax,
                    originCountry = originCountry,
                    voteAverageMin = voteAverageMin
                )
                
                if (response.isSuccess) {
                    val movies = response.getOrNull()?.results
                    if (!movies.isNullOrEmpty()) {
                        Result.success(movies.random())
                    } else {
                        Result.success(null)
                    }
                } else {
                    Result.failure(response.exceptionOrNull() ?: Exception("Erro desconhecido"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Busca detalhes de um filme
     */
    suspend fun getMovieDetails(movieId: Int): Result<MovieDetails> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getMovieDetails(movieId)
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Busca créditos (elenco e equipe) de um filme
     */
    suspend fun getMovieCredits(movieId: Int): Result<MovieCredits> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getMovieCredits(movieId)
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Busca filmes por texto
     */
    suspend fun searchMovies(query: String, page: Int = 1): Result<TMDBListResponse<Movie>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.searchMovies(query, page)
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    // ========== SÉRIES ==========

    /**
     * Busca séries populares
     */
    suspend fun getPopularTVShows(page: Int = 1): Result<TMDBListResponse<TVShow>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getPopularTVShows(page)
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Busca séries com melhor avaliação
     */
    suspend fun getTopRatedTVShows(page: Int = 1): Result<TMDBListResponse<TVShow>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getTopRatedTVShows(page)
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Busca séries no ar atualmente
     */
    suspend fun getOnTheAirTVShows(page: Int = 1): Result<TMDBListResponse<TVShow>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getOnTheAirTVShows(page)
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Busca séries por gênero com filtros
     */
    suspend fun discoverTVShows(
        page: Int = 1,
        genreIds: List<Int>? = null,
        year: Int? = null,
        originCountry: String? = null,
        voteAverageMin: Double? = null
    ): Result<TMDBListResponse<TVShow>> {
        return withContext(Dispatchers.IO) {
            try {
                val genreIdsString = genreIds?.joinToString(",")
                val response = api.discoverTVShows(
                    page = page,
                    genreIds = genreIdsString,
                    year = year,
                    originCountry = originCountry,
                    voteAverageMin = voteAverageMin
                )
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Busca uma série aleatória com base em filtros
     * Útil para a funcionalidade de sorteio
     */
    suspend fun getRandomTVShow(
        genreIds: List<Int>? = null,
        year: Int? = null,
        originCountry: String? = null,
        voteAverageMin: Double? = null
    ): Result<TVShow?> {
        return withContext(Dispatchers.IO) {
            try {
                val randomPage = (1..5).random()
                val response = discoverTVShows(
                    page = randomPage,
                    genreIds = genreIds,
                    year = year,
                    originCountry = originCountry,
                    voteAverageMin = voteAverageMin
                )
                
                if (response.isSuccess) {
                    val tvShows = response.getOrNull()?.results
                    if (!tvShows.isNullOrEmpty()) {
                        Result.success(tvShows.random())
                    } else {
                        Result.success(null)
                    }
                } else {
                    Result.failure(response.exceptionOrNull() ?: Exception("Erro desconhecido"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Busca detalhes de uma série
     */
    suspend fun getTVShowDetails(tvId: Int): Result<TVShowDetails> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getTVShowDetails(tvId)
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Busca séries por texto
     */
    suspend fun searchTVShows(query: String, page: Int = 1): Result<TMDBListResponse<TVShow>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.searchTVShows(query, page)
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    // ========== GÊNEROS ==========

    /**
     * Lista todos os gêneros de filmes
     */
    suspend fun getMovieGenres(): Result<List<Genre>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getMovieGenres()
                Result.success(response.genres)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Lista todos os gêneros de séries
     */
    suspend fun getTVGenres(): Result<List<Genre>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getTVGenres()
                Result.success(response.genres)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
