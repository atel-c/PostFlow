package fr.atelc.postflow.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import fr.atelc.postflow.ui.components.EmptyState
import fr.atelc.postflow.ui.components.ErrorView
import fr.atelc.postflow.ui.components.LoadingView
import fr.atelc.postflow.ui.components.PostDetailCard
import fr.atelc.postflow.ui.viewmodel.PostViewModel

@Composable
fun PostDetailScreen(
    postId: Int,
    viewModel: PostViewModel,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
    ) {

    val uiState by viewModel.postDetailUiState.collectAsState()

    // Déclenche le chargement dès que le postId change
    LaunchedEffect(postId) {
        viewModel.loadPostDetail(postId)
    }

    Box(
        modifier = modifier.fillMaxSize()
        ) {
        when {
            uiState.isLoading -> {
                LoadingView()
            }

            uiState.error != null -> {
                val errorMessage = uiState.error ?: "Erreur inconnue"
                ErrorView(message = errorMessage)
            }

            uiState.post == null -> {
                EmptyState(
                    title = "Post introuvable",
                    message = "Le post demandé n'existe pas."
                )
            }

            else -> {
                val currentPost = uiState.post

                if (currentPost != null) {
                    PostDetailCard(
                        post = currentPost,
                        onFavoriteClick = {
                            viewModel.toggleFavorite(currentPost.id, !currentPost.isFavorite)
                        }
                    )
                }
            }
        }
    }
}
