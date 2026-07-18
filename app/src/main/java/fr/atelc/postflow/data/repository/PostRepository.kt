package fr.atelc.postflow.data.repository

import kotlinx.coroutines.flow.Flow
import fr.atelc.postflow.models.Post

interface PostRepository {

    // Récupérer tous les posts (local + sync API)
    fun getPosts(): Flow<List<Post>>

    // Récupérer un post par son id
    suspend fun getPostById(id: Int): Post?

    // Synchroniser les posts depuis l'API vers Room
    suspend fun syncPosts()

    // Mettre à jour le statut favori
    suspend fun toggleFavorite(id: Int, isFavorite: Boolean)

    // Récupérer les favoris
    fun getFavoritePosts(): Flow<List<Post>>

}
