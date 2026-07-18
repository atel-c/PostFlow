package fr.atelc.postflow.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PostDao {
        // Récupérer tous les posts
        @Query("SELECT * FROM posts")
        fun getAllPosts(): Flow<List<PostEntity>>

        // Récupérer un post par son id
        @Query("SELECT * FROM posts WHERE id = :id")
        suspend fun getPostById(id: Int): PostEntity?

        // Insérer une liste de posts (remplace en cas de conflit)
        @Insert(onConflict = OnConflictStrategy.REPLACE)
        suspend fun insertPosts(posts: List<PostEntity>)

        // Mettre à jour le statut favori d'un post
        @Query("UPDATE posts SET isFavorite = :isFavorite WHERE id = :id")
        suspend fun updateFavorite(id: Int, isFavorite: Boolean)

        // Récupérer uniquement les favoris
        @Query("SELECT * FROM posts WHERE isFavorite = 1")
        fun getFavoritePosts(): Flow<List<PostEntity>>

        // Récupérer un instantané des identifiants des posts favoris pour la synchronisation.
        @Query("SELECT id FROM posts WHERE isFavorite = 1")
        suspend fun getFavoriteIdsSnapshot(): List<Int>

}
