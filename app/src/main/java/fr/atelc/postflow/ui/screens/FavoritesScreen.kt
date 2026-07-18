package fr.atelc.postflow.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import fr.atelc.postflow.ui.components.EmptyState
import fr.atelc.postflow.ui.components.ErrorView
import fr.atelc.postflow.ui.components.LoadingView
import fr.atelc.postflow.ui.components.PostCard
import fr.atelc.postflow.ui.viewmodel.PostViewModel

@Composable
fun FavoritesScreen(
    viewModel: PostViewModel,
    onPostClick: (Int) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
    ) {

    val uiState by viewModel.favoritesUiState.collectAsState()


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

            uiState.posts.isEmpty() -> {
                EmptyState(
                    title = "Aucun favori",
                    message = "Ajoutez des posts à vos favoris pour les retrouver ici.",
                )
            }


            else -> {
                LazyColumn(
                    contentPadding = PaddingValues(
                        top = 16.dp,
                        bottom = 16.dp,
                        start = 12.dp,
                        end = 12.dp
                    ),

                    verticalArrangement = Arrangement.spacedBy(10.dp)

                    ) {
                    items(uiState.posts) { post ->
                        PostCard(
                            post = post,
                            onPostClick = { onPostClick(post.id) },
                            onFavoriteClick = {
                                viewModel.toggleFavorite(post.id, !post.isFavorite)
                            }
                        )

                    }
                }
            }
        }
    }
}
