package com.filmory.data.model

import com.google.gson.annotations.SerializedName

/**
 * Modelo de resposta da API TMDB para filmes
 */
data class Movie(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("title")
    val title: String,
    
    @SerializedName("original_title")
    val originalTitle: String? = null,
    
    @SerializedName("overview")
    val overview: String? = null,
    
    @SerializedName("poster_path")
    val posterPath: String? = null,
    
    @SerializedName("backdrop_path")
    val backdropPath: String? = null,
    
    @SerializedName("release_date")
    val releaseDate: String? = null,
    
    @SerializedName("genre_ids")
    val genreIds: List<Int>? = null,
    
    @SerializedName("vote_average")
    val voteAverage: Double? = null,
    
    @SerializedName("vote_count")
    val voteCount: Int? = null,
    
    @SerializedName("popularity")
    val popularity: Double? = null,
    
    @SerializedName("adult")
    val adult: Boolean? = false,
    
    @SerializedName("runtime")
    val runtime: Int? = null,
    
    @SerializedName("genres")
    val genres: List<Genre>? = null
) {
    fun getPosterUrl(size: String = "w500"): String? {
        return posterPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }
    
    fun getBackdropUrl(size: String = "w1280"): String? {
        return backdropPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }
    
    fun getYear(): String? {
        return releaseDate?.take(4)
    }
    
    fun getRuntimeFormatted(): String? {
        return runtime?.let {
            val hours = it / 60
            val minutes = it % 60
            if (hours > 0) "${hours}h ${minutes}min" else "${minutes}min"
        }
    }
}

/**
 * Modelo de resposta da API TMDB para séries
 */
data class TVShow(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("original_name")
    val originalName: String? = null,
    
    @SerializedName("overview")
    val overview: String? = null,
    
    @SerializedName("poster_path")
    val posterPath: String? = null,
    
    @SerializedName("backdrop_path")
    val backdropPath: String? = null,
    
    @SerializedName("first_air_date")
    val firstAirDate: String? = null,
    
    @SerializedName("genre_ids")
    val genreIds: List<Int>? = null,
    
    @SerializedName("vote_average")
    val voteAverage: Double? = null,
    
    @SerializedName("vote_count")
    val voteCount: Int? = null,
    
    @SerializedName("popularity")
    val popularity: Double? = null,
    
    @SerializedName("number_of_seasons")
    val numberOfSeasons: Int? = null,
    
    @SerializedName("number_of_episodes")
    val numberOfEpisodes: Int? = null,
    
    @SerializedName("genres")
    val genres: List<Genre>? = null
) {
    fun getPosterUrl(size: String = "w500"): String? {
        return posterPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }
    
    fun getBackdropUrl(size: String = "w1280"): String? {
        return backdropPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }
    
    fun getYear(): String? {
        return firstAirDate?.take(4)
    }
}

/**
 * Gênero
 */
data class Genre(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("name")
    val name: String
)

/**
 * Resposta paginada de filmes
 */
data class MovieResponse(
    @SerializedName("page")
    val page: Int,
    
    @SerializedName("results")
    val results: List<Movie>,
    
    @SerializedName("total_pages")
    val totalPages: Int,
    
    @SerializedName("total_results")
    val totalResults: Int
)

/**
 * Resposta paginada de séries
 */
data class TVShowResponse(
    @SerializedName("page")
    val page: Int,
    
    @SerializedName("results")
    val results: List<TVShow>,
    
    @SerializedName("total_pages")
    val totalPages: Int,
    
    @SerializedName("total_results")
    val totalResults: Int
)

/**
 * Resposta de gêneros
 */
data class GenresResponse(
    @SerializedName("genres")
    val genres: List<Genre>
)
