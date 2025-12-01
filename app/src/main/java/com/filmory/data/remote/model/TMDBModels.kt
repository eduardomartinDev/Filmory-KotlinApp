package com.filmory.data.remote.model

import com.google.gson.annotations.SerializedName

/**
 * Modelos de dados para a API do TMDB
 */

/**
 * Resposta de listagem de filmes/séries
 */
data class TMDBListResponse<T>(
    @SerializedName("page")
    val page: Int,
    @SerializedName("results")
    val results: List<T>,
    @SerializedName("total_pages")
    val totalPages: Int,
    @SerializedName("total_results")
    val totalResults: Int
)

/**
 * Modelo de Filme
 */
data class Movie(
    @SerializedName("id")
    val id: Int,
    @SerializedName("title")
    val title: String,
    @SerializedName("original_title")
    val originalTitle: String?,
    @SerializedName("overview")
    val overview: String?,
    @SerializedName("poster_path")
    val posterPath: String?,
    @SerializedName("backdrop_path")
    val backdropPath: String?,
    @SerializedName("release_date")
    val releaseDate: String?,
    @SerializedName("vote_average")
    val voteAverage: Float,
    @SerializedName("vote_count")
    val voteCount: Int,
    @SerializedName("popularity")
    val popularity: Float,
    @SerializedName("adult")
    val adult: Boolean,
    @SerializedName("genre_ids")
    val genreIds: List<Int>,
    @SerializedName("original_language")
    val originalLanguage: String?,
    @SerializedName("video")
    val video: Boolean
) {
    /**
     * Retorna a URL completa do poster
     */
    fun getPosterUrl(size: String = "w500"): String? {
        return posterPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    /**
     * Retorna a URL completa do backdrop
     */
    fun getBackdropUrl(size: String = "w1280"): String? {
        return backdropPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    /**
     * Retorna o ano de lançamento
     */
    fun getReleaseYear(): String? {
        return releaseDate?.split("-")?.firstOrNull()
    }
}

/**
 * Modelo de Série
 */
data class TVShow(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("original_name")
    val originalName: String?,
    @SerializedName("overview")
    val overview: String?,
    @SerializedName("poster_path")
    val posterPath: String?,
    @SerializedName("backdrop_path")
    val backdropPath: String?,
    @SerializedName("first_air_date")
    val firstAirDate: String?,
    @SerializedName("vote_average")
    val voteAverage: Float,
    @SerializedName("vote_count")
    val voteCount: Int,
    @SerializedName("popularity")
    val popularity: Float,
    @SerializedName("genre_ids")
    val genreIds: List<Int>,
    @SerializedName("original_language")
    val originalLanguage: String?,
    @SerializedName("origin_country")
    val originCountry: List<String>
) {
    /**
     * Retorna a URL completa do poster
     */
    fun getPosterUrl(size: String = "w500"): String? {
        return posterPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    /**
     * Retorna a URL completa do backdrop
     */
    fun getBackdropUrl(size: String = "w1280"): String? {
        return backdropPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    /**
     * Retorna o ano de lançamento
     */
    fun getFirstAirYear(): String? {
        return firstAirDate?.split("-")?.firstOrNull()
    }
}

/**
 * Detalhes completos de um Filme
 */
data class MovieDetails(
    @SerializedName("id")
    val id: Int,
    @SerializedName("title")
    val title: String,
    @SerializedName("original_title")
    val originalTitle: String?,
    @SerializedName("overview")
    val overview: String?,
    @SerializedName("poster_path")
    val posterPath: String?,
    @SerializedName("backdrop_path")
    val backdropPath: String?,
    @SerializedName("release_date")
    val releaseDate: String?,
    @SerializedName("vote_average")
    val voteAverage: Float,
    @SerializedName("vote_count")
    val voteCount: Int,
    @SerializedName("runtime")
    val runtime: Int?,
    @SerializedName("genres")
    val genres: List<Genre>,
    @SerializedName("budget")
    val budget: Long,
    @SerializedName("revenue")
    val revenue: Long,
    @SerializedName("tagline")
    val tagline: String?,
    @SerializedName("status")
    val status: String
) {
    fun getPosterUrl(size: String = "w500"): String? {
        return posterPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    fun getBackdropUrl(size: String = "w1280"): String? {
        return backdropPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    fun getReleaseYear(): String? {
        return releaseDate?.split("-")?.firstOrNull()
    }

    fun getRuntimeFormatted(): String? {
        return runtime?.let {
            val hours = it / 60
            val minutes = it % 60
            "${hours}h ${minutes}min"
        }
    }
}

/**
 * Detalhes completos de uma Série
 */
data class TVShowDetails(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("original_name")
    val originalName: String?,
    @SerializedName("overview")
    val overview: String?,
    @SerializedName("poster_path")
    val posterPath: String?,
    @SerializedName("backdrop_path")
    val backdropPath: String?,
    @SerializedName("first_air_date")
    val firstAirDate: String?,
    @SerializedName("last_air_date")
    val lastAirDate: String?,
    @SerializedName("vote_average")
    val voteAverage: Float,
    @SerializedName("vote_count")
    val voteCount: Int,
    @SerializedName("genres")
    val genres: List<Genre>,
    @SerializedName("number_of_seasons")
    val numberOfSeasons: Int,
    @SerializedName("number_of_episodes")
    val numberOfEpisodes: Int,
    @SerializedName("status")
    val status: String,
    @SerializedName("tagline")
    val tagline: String?
) {
    fun getPosterUrl(size: String = "w500"): String? {
        return posterPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    fun getBackdropUrl(size: String = "w1280"): String? {
        return backdropPath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }

    fun getFirstAirYear(): String? {
        return firstAirDate?.split("-")?.firstOrNull()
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
 * Resposta de lista de gêneros
 */
data class GenreListResponse(
    @SerializedName("genres")
    val genres: List<Genre>
)

/**
 * Créditos de um filme (elenco e equipe)
 */
data class MovieCredits(
    @SerializedName("id")
    val id: Int,
    @SerializedName("cast")
    val cast: List<CastMember>,
    @SerializedName("crew")
    val crew: List<CrewMember>
) {
    fun getDirector(): CrewMember? {
        return crew.find { it.job == "Director" }
    }
}

/**
 * Membro do elenco
 */
data class CastMember(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("character")
    val character: String,
    @SerializedName("profile_path")
    val profilePath: String?,
    @SerializedName("order")
    val order: Int
) {
    fun getProfileUrl(size: String = "w185"): String? {
        return profilePath?.let { "https://image.tmdb.org/t/p/$size$it" }
    }
}

/**
 * Membro da equipe
 */
data class CrewMember(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("job")
    val job: String,
    @SerializedName("department")
    val department: String,
    @SerializedName("profile_path")
    val profilePath: String?
)
