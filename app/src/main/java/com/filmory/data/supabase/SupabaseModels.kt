package com.filmory.data.supabase

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Modelo de Usuário no Supabase
 */
@Serializable
data class SupabaseUser(
    @SerialName("id")
    val id: String = "",
    
    @SerialName("user_id")
    val userId: String = "",
    
    @SerialName("name")
    val name: String = "",
    
    @SerialName("email")
    val email: String = "",
    
    @SerialName("birth_date")
    val birthDate: String? = null,
    
    @SerialName("bio")
    val bio: String = "",
    
    @SerialName("location")
    val location: String = "",
    
    @SerialName("photo_url")
    val photoUrl: String? = null,
    
    @SerialName("banner_url")
    val bannerUrl: String? = null,
    
    @SerialName("favorite_genres")
    val favoriteGenres: List<Int> = emptyList(),
    
    @SerialName("total_points")
    val totalPoints: Int = 0,
    
    @SerialName("completed_challenges")
    val completedChallenges: Int = 0,
    
    @SerialName("posts_count")
    val postsCount: Int = 0,
    
    @SerialName("followers_count")
    val followersCount: Int = 0,
    
    @SerialName("following_count")
    val followingCount: Int = 0,
    
    @SerialName("created_at")
    val createdAt: String? = null,
    
    @SerialName("updated_at")
    val updatedAt: String? = null
)

/**
 * Modelo para inserir novo usuário
 */
@Serializable
data class SupabaseUserInsert(
    @SerialName("user_id")
    val userId: String,
    
    @SerialName("name")
    val name: String,
    
    @SerialName("email")
    val email: String,
    
    @SerialName("birth_date")
    val birthDate: String? = null,
    
    @SerialName("bio")
    val bio: String = "",
    
    @SerialName("location")
    val location: String = "",
    
    @SerialName("favorite_genres")
    val favoriteGenres: List<Int> = emptyList()
)

/**
 * Modelo para atualizar usuário
 */
@Serializable
data class SupabaseUserUpdate(
    @SerialName("name")
    val name: String? = null,
    
    @SerialName("bio")
    val bio: String? = null,
    
    @SerialName("location")
    val location: String? = null,
    
    @SerialName("photo_url")
    val photoUrl: String? = null,
    
    @SerialName("banner_url")
    val bannerUrl: String? = null,
    
    @SerialName("favorite_genres")
    val favoriteGenres: List<Int>? = null
)

/**
 * Modelo de Relacionamento (Follow)
 */
@Serializable
data class SupabaseFollow(
    @SerialName("id")
    val id: String = "",
    
    @SerialName("follower_id")
    val followerId: String = "",
    
    @SerialName("following_id")
    val followingId: String = "",
    
    @SerialName("created_at")
    val createdAt: String? = null
)
