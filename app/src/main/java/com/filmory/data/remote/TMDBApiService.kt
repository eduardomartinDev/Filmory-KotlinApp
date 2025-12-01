package com.filmory.data.remote

import com.filmory.data.model.*
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * API Service para TMDB
 */
interface TMDBApiService {
    
    /**
     * Buscar filmes populares
     */
    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR"
    ): Response<MovieResponse>
    
    /**
     * Buscar filmes por nome
     */
    @GET("search/movie")
    suspend fun searchMovies(
        @Query("query") query: String,
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR"
    ): Response<MovieResponse>
    
    /**
     * Buscar detalhes de um filme
     */
    @GET("movie/{movie_id}")
    suspend fun getMovieDetails(
        @Path("movie_id") movieId: Int,
        @Query("language") language: String = "pt-BR"
    ): Response<Movie>
    
    /**
     * Descobrir filmes com filtros
     */
    @GET("discover/movie")
    suspend fun discoverMovies(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR",
        @Query("sort_by") sortBy: String = "popularity.desc",
        @Query("with_genres") withGenres: String? = null,
        @Query("primary_release_year") year: Int? = null,
        @Query("with_runtime.gte") minRuntime: Int? = null,
        @Query("with_runtime.lte") maxRuntime: Int? = null,
        @Query("with_origin_country") originCountry: String? = null,
        @Query("vote_average.gte") voteAverageMin: Double? = null
    ): Response<MovieResponse>
    
    /**
     * Buscar séries populares
     */
    @GET("tv/popular")
    suspend fun getPopularTVShows(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR"
    ): Response<TVShowResponse>
    
    /**
     * Buscar séries por nome
     */
    @GET("search/tv")
    suspend fun searchTVShows(
        @Query("query") query: String,
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR"
    ): Response<TVShowResponse>
    
    /**
     * Buscar detalhes de uma série
     */
    @GET("tv/{tv_id}")
    suspend fun getTVShowDetails(
        @Path("tv_id") tvId: Int,
        @Query("language") language: String = "pt-BR"
    ): Response<TVShow>
    
    /**
     * Descobrir séries com filtros
     */
    @GET("discover/tv")
    suspend fun discoverTVShows(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "pt-BR",
        @Query("sort_by") sortBy: String = "popularity.desc",
        @Query("with_genres") withGenres: String? = null,
        @Query("first_air_date_year") year: Int? = null,
        @Query("with_origin_country") originCountry: String? = null,
        @Query("vote_average.gte") voteAverageMin: Double? = null
    ): Response<TVShowResponse>
    
    /**
     * Buscar gêneros de filmes
     */
    @GET("genre/movie/list")
    suspend fun getMovieGenres(
        @Query("language") language: String = "pt-BR"
    ): Response<GenresResponse>
    
    /**
     * Buscar gêneros de séries
     */
    @GET("genre/tv/list")
    suspend fun getTVGenres(
        @Query("language") language: String = "pt-BR"
    ): Response<GenresResponse>
}
