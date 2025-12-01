package com.filmory.data.remote.api

import com.filmory.data.remote.model.*
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Interface da API do TMDB
 * Define todos os endpoints utilizados no app
 */
interface TMDBApi {

    // ========== FILMES ==========

    /**
     * Busca filmes populares
     */
    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR"
    ): TMDBListResponse<Movie>

    /**
     * Busca filmes em alta
     */
    @GET("movie/top_rated")
    suspend fun getTopRatedMovies(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR"
    ): TMDBListResponse<Movie>

    /**
     * Busca filmes em cartaz
     */
    @GET("movie/now_playing")
    suspend fun getNowPlayingMovies(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR"
    ): TMDBListResponse<Movie>

    /**
     * Busca filmes por gênero
     */
    @GET("discover/movie")
    suspend fun discoverMovies(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR",
        @Query("with_genres") genreIds: String? = null,
        @Query("sort_by") sortBy: String = "popularity.desc",
        @Query("primary_release_year") year: Int? = null,
        @Query("with_runtime.gte") runtimeMin: Int? = null,
        @Query("with_runtime.lte") runtimeMax: Int? = null,
        @Query("with_origin_country") originCountry: String? = null,
        @Query("vote_average.gte") voteAverageMin: Double? = null
    ): TMDBListResponse<Movie>

    /**
     * Busca detalhes de um filme específico
     */
    @GET("movie/{movie_id}")
    suspend fun getMovieDetails(
        @Path("movie_id") movieId: Int,
        @Query("language") language: String = "pt-BR"
    ): MovieDetails

    /**
     * Busca créditos (elenco e equipe) de um filme
     */
    @GET("movie/{movie_id}/credits")
    suspend fun getMovieCredits(
        @Path("movie_id") movieId: Int,
        @Query("language") language: String = "pt-BR"
    ): MovieCredits

    /**
     * Busca filmes por texto
     */
    @GET("search/movie")
    suspend fun searchMovies(
        @Query("query") query: String,
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR"
    ): TMDBListResponse<Movie>

    // ========== SÉRIES ==========

    /**
     * Busca séries populares
     */
    @GET("tv/popular")
    suspend fun getPopularTVShows(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR"
    ): TMDBListResponse<TVShow>

    /**
     * Busca séries em alta
     */
    @GET("tv/top_rated")
    suspend fun getTopRatedTVShows(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR"
    ): TMDBListResponse<TVShow>

    /**
     * Busca séries no ar
     */
    @GET("tv/on_the_air")
    suspend fun getOnTheAirTVShows(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR"
    ): TMDBListResponse<TVShow>

    /**
     * Busca séries por gênero
     */
    @GET("discover/tv")
    suspend fun discoverTVShows(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR",
        @Query("with_genres") genreIds: String? = null,
        @Query("sort_by") sortBy: String = "popularity.desc",
        @Query("first_air_date_year") year: Int? = null,
        @Query("with_origin_country") originCountry: String? = null,
        @Query("vote_average.gte") voteAverageMin: Double? = null
    ): TMDBListResponse<TVShow>

    /**
     * Busca detalhes de uma série específica
     */
    @GET("tv/{tv_id}")
    suspend fun getTVShowDetails(
        @Path("tv_id") tvId: Int,
        @Query("language") language: String = "pt-BR"
    ): TVShowDetails

    /**
     * Busca séries por texto
     */
    @GET("search/tv")
    suspend fun searchTVShows(
        @Query("query") query: String,
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR"
    ): TMDBListResponse<TVShow>

    // ========== GÊNEROS ==========

    /**
     * Lista todos os gêneros de filmes
     */
    @GET("genre/movie/list")
    suspend fun getMovieGenres(
        @Query("language") language: String = "pt-BR"
    ): GenreListResponse

    /**
     * Lista todos os gêneros de séries
     */
    @GET("genre/tv/list")
    suspend fun getTVGenres(
        @Query("language") language: String = "pt-BR"
    ): GenreListResponse
}
