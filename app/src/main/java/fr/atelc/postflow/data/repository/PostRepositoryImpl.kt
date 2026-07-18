package fr.atelc.postflow.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

import fr.atelc.postflow.data.local.PostDao
import fr.atelc.postflow.data.mappers.toDomain
import fr.atelc.postflow.data.mappers.toEntity
import fr.atelc.postflow.data.remote.PostApiService
import fr.atelc.postflow.models.Post

// @Inject constructor — Indique à Hilt qu'il doit
//fournir cette classe et ses dépendances automatiquement.
class PostRepositoryImpl @Inject constructor(
    private val dao: PostDao,
    private val api: PostApiService
    ) : PostRepository {
    // Lit depuis Room en continu (Flow)
    // et convertit chaque PostEntity en Post
    override fun getPosts(): Flow<List<Post>> {
        return dao.getAllPosts().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    // Lit un post depuis Room par son id
    override suspend fun getPostById(id: Int): Post? {
        return dao.getPostById(id)?.toDomain()
    }


    override suspend fun syncPosts() {

        // 1. Récupérer les favoris locaux actuels (action suspend one-shot).
        val favoriteIds = dao.getFavoriteIdsSnapshot()

        // 2. Récupérer les posts frais du réseau.
        val posts = api.getPosts()

        // 3. Fusionner les favoris locaux dans les données du réseau.
        val entities = posts.map { networkPost ->
            networkPost.toDomain()
            .copy(isFavorite = favoriteIds.contains(networkPost.id))
            .toEntity()
            }

        // 4. Insérer en base (REPLACE met à jour le texte, mais garde le favori !)
        dao.insertPosts(entities)
    }

    // Met à jour isFavorite dans Room
    override suspend fun toggleFavorite(id: Int, isFavorite: Boolean) {
        dao.updateFavorite(id, isFavorite)
    }

    // Lit uniquement les favoris depuis Room
    override fun getFavoritePosts(): Flow<List<Post>> {
        return dao.getFavoritePosts().map { entities ->
            entities.map { it.toDomain() }
        }
    }
}
