package com.filmory.data.supabase

import android.content.ContentResolver
import android.net.Uri
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SupabaseRepository @Inject constructor() {
    
    private val client = SupabaseClientInstance.client
    
    // ========== AUTHENTICATION ==========
    
    suspend fun signUp(email: String, password: String, name: String): Result<String> {
        return try {
            withContext(Dispatchers.IO) {
                val authResult = client.auth.signUpWith(Email) {
                    this.email = email
                    this.password = password
                }
                
                val user = authResult ?: throw Exception("Authentication failed")
                val userId = user.id ?: throw Exception("User ID not found")
                
                // Retorna o userId - o perfil será criado depois com createUserProfile
                Result.success(userId)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun signIn(email: String, password: String): Result<String> {
        return try {
            withContext(Dispatchers.IO) {
                val authResult = client.auth.signInWith(Email) {
                    this.email = email
                    this.password = password
                }
                
                val user = authResult ?: throw Exception("Authentication failed")
                val userId = client.auth.currentUserOrNull()?.id ?: throw Exception("User ID not found")
                Result.success(userId)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun signOut(): Result<Unit> {
        return try {
            withContext(Dispatchers.IO) {
                client.auth.signOut()
                Result.success(Unit)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun getCurrentUserId(): String? {
        return try {
            client.auth.currentUserOrNull()?.id
        } catch (e: Exception) {
            null
        }
    }
    
    fun getCurrentUserEmail(): String? {
        return try {
            client.auth.currentUserOrNull()?.email
        } catch (e: Exception) {
            null
        }
    }
    
    fun isUserLoggedIn(): Boolean {
        return client.auth.currentUserOrNull() != null
    }
    
    // ========== USER PROFILE ==========
    
    suspend fun createUserProfile(authUserId: String, userInsert: SupabaseUserInsert): Result<Unit> {
        return try {
            withContext(Dispatchers.IO) {
                // Criar mapa para inserção
                val userData = buildMap<String, Any?> {
                    put("id", authUserId)
                    put("user_id", userInsert.userId)
                    put("name", userInsert.name)
                    put("email", userInsert.email)
                    put("birth_date", userInsert.birthDate)
                    put("bio", userInsert.bio)
                    put("location", userInsert.location)
                    put("favorite_genres", userInsert.favoriteGenres)
                }
                
                client.from("users").insert(userData)
                Result.success(Unit)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getUserProfile(userId: String): Result<SupabaseUser> {
        return try {
            withContext(Dispatchers.IO) {
                val users = client.from("users")
                    .select {
                        filter {
                            eq("id", userId)
                        }
                    }
                    .decodeList<SupabaseUser>()
                
                if (users.isEmpty()) {
                    throw Exception("User not found")
                }
                
                Result.success(users.first())
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun updateUserProfile(userId: String, updates: SupabaseUserUpdate): Result<Unit> {
        return try {
            withContext(Dispatchers.IO) {
                // Criar mapa apenas com valores não-nulos
                val updateMap = mutableMapOf<String, Any>()
                updates.name?.let { updateMap["name"] = it }
                updates.bio?.let { updateMap["bio"] = it }
                updates.location?.let { updateMap["location"] = it }
                updates.photoUrl?.let { updateMap["photo_url"] = it }
                updates.bannerUrl?.let { updateMap["banner_url"] = it }
                updates.favoriteGenres?.let { updateMap["favorite_genres"] = it }
                
                client.from("users")
                    .update(updateMap) {
                        filter {
                            eq("id", userId)
                        }
                    }
                Result.success(Unit)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun searchUsers(query: String): Result<List<SupabaseUser>> {
        return try {
            withContext(Dispatchers.IO) {
                val users = client.from("users")
                    .select {
                        filter {
                            ilike("name", "%$query%")
                        }
                        limit(20)
                    }
                    .decodeList<SupabaseUser>()
                
                Result.success(users)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ========== STORAGE ==========
    
    suspend fun uploadProfilePhoto(userId: String, imageUri: Uri, contentResolver: android.content.ContentResolver): Result<String> {
        return try {
            withContext(Dispatchers.IO) {
                val filename = "profile_$userId.jpg"
                val bucket = client.storage.from("profile-photos")
                
                // Ler bytes da imagem
                val inputStream = contentResolver.openInputStream(imageUri)
                    ?: throw Exception("Cannot open image")
                val bytes = inputStream.readBytes()
                inputStream.close()
                
                // Upload
                bucket.upload(filename, bytes, upsert = true)
                
                // Obter URL pública
                val publicUrl = bucket.publicUrl(filename)
                
                Result.success(publicUrl)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun uploadBannerPhoto(userId: String, imageUri: Uri, contentResolver: android.content.ContentResolver): Result<String> {
        return try {
            withContext(Dispatchers.IO) {
                val filename = "banner_$userId.jpg"
                val bucket = client.storage.from("banner-photos")
                
                // Ler bytes da imagem
                val inputStream = contentResolver.openInputStream(imageUri)
                    ?: throw Exception("Cannot open image")
                val bytes = inputStream.readBytes()
                inputStream.close()
                
                // Upload
                bucket.upload(filename, bytes, upsert = true)
                
                // Obter URL pública
                val publicUrl = bucket.publicUrl(filename)
                
                Result.success(publicUrl)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ========== FOLLOW SYSTEM ==========
    
    suspend fun followUser(currentUserId: String, targetUserId: String): Result<Unit> {
        return try {
            withContext(Dispatchers.IO) {
                // Inserir relacionamento
                client.from("follows").insert(
                    mapOf(
                        "follower_id" to currentUserId,
                        "following_id" to targetUserId
                    )
                )
                
                Result.success(Unit)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun unfollowUser(currentUserId: String, targetUserId: String): Result<Unit> {
        return try {
            withContext(Dispatchers.IO) {
                client.from("follows")
                    .delete {
                        filter {
                            eq("follower_id", currentUserId)
                            eq("following_id", targetUserId)
                        }
                    }
                
                Result.success(Unit)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun isFollowing(currentUserId: String, targetUserId: String): Result<Boolean> {
        return try {
            withContext(Dispatchers.IO) {
                val follows = client.from("follows")
                    .select {
                        filter {
                            eq("follower_id", currentUserId)
                            eq("following_id", targetUserId)
                        }
                    }
                    .decodeList<SupabaseFollow>()
                
                Result.success(follows.isNotEmpty())
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ========== TEST CONNECTION ==========
    
    suspend fun testConnection(): Result<String> {
        return try {
            withContext(Dispatchers.IO) {
                val users = client.from("users")
                    .select()
                    .decodeList<SupabaseUser>()
                
                Result.success("✅ Conectado! ${users.size} usuários encontrados")
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
