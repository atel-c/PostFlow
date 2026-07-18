package fr.atelc.postflow.ui.viewmodel

import fr.atelc.postflow.models.Post

// État de la liste des posts
data class PostsUiState(
    val posts: List<Post> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

// État du détail d'un post
data class PostDetailUiState(
    val post: Post? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
