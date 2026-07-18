package fr.atelc.postflow.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

import fr.atelc.postflow.data.repository.PostRepository

@HiltViewModel
class PostViewModel @Inject constructor(
    private val repository: PostRepository
    ) : ViewModel() {

    // État de la liste
    private val _postsUiState = MutableStateFlow(PostsUiState())
    val postsUiState: StateFlow<PostsUiState> = _postsUiState.asStateFlow()

    // État du détail
    private val _postDetailUiState = MutableStateFlow(PostDetailUiState())
    val postDetailUiState: StateFlow<PostDetailUiState> = _postDetailUiState.asStateFlow()

    // État des favoris
    private val _favoritesUiState = MutableStateFlow(PostsUiState())
    val favoritesUiState: StateFlow<PostsUiState> = _favoritesUiState.asStateFlow()

    init {
        // Au démarrage : on observe Room et on sync l'API
        observePosts()
        observeFavorites()
        syncPosts()
    }

    // Observe Room en temps réel
    private fun observePosts() {
        repository.getPosts()
            .onEach { posts ->
                _postsUiState.update { it.copy(posts = posts, isLoading = false) }
            }
            .catch { e ->
                _postsUiState.update { it.copy(error = e.message, isLoading = false) }
            }
            .launchIn(viewModelScope)
    }

    // Observe les favoris en temps réel
    private fun observeFavorites() {
        repository.getFavoritePosts()
            .onEach { posts ->
                _favoritesUiState.update { it.copy(posts = posts, isLoading = false) }
            }
            .catch { e ->
                _favoritesUiState.update { it.copy(error = e.message, isLoading = false) }
            }
            .launchIn(viewModelScope)
    }

    // Synchronise l'API vers Room
    fun syncPosts() {
        viewModelScope.launch {
            _postsUiState.update { it.copy(isLoading = true) }
            try {
                repository.syncPosts()
            } catch (e: Exception) {
                _postsUiState.update { it.copy(error = e.message, isLoading = false) }
            }
        }
    }

    // Charge le détail d'un post
    fun loadPostDetail(id: Int) {
        viewModelScope.launch {
            _postDetailUiState.update { it.copy(isLoading = true) }
            try {
                val post = repository.getPostById(id)
                _postDetailUiState.update { it.copy(post = post, isLoading = false) }
            } catch (e: Exception) {
                _postDetailUiState.update { it.copy(error = e.message, isLoading = false) }
            }
        }
    }

    // Bascule le statut favori
    fun toggleFavorite(id: Int, isFavorite: Boolean) {
        viewModelScope.launch {

           // 1. On met à jour la base de données Room (action unique / suspend)
            repository.toggleFavorite(id, isFavorite)

            // 2. LE CHANGEMENT : On met à jour chirurgicalement l'écran de détail s'il est affiché
            val currentDetail = _postDetailUiState.value.post
            if (currentDetail != null && currentDetail.id == id) {
                _postDetailUiState.update { currentState ->
                    currentState.copy(
                        post = currentDetail.copy(isFavorite = isFavorite)
                    )
                }
            }

        }
    }
}
