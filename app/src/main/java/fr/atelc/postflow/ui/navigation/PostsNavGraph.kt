package fr.atelc.postflow.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import fr.atelc.postflow.ui.screens.FavoritesScreen
import fr.atelc.postflow.ui.screens.PostDetailScreen
import fr.atelc.postflow.ui.screens.PostsScreen
import fr.atelc.postflow.ui.viewmodel.PostViewModel

@Composable
fun PostsNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
    ) {

    val viewModel: PostViewModel = hiltViewModel()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.Posts.route,
        modifier = modifier
    ) {
        composable(NavRoutes.Posts.route) {
            PostsScreen(
                viewModel = viewModel,
                onPostClick = { postId ->
                    navController.navigate(NavRoutes.PostDetail.createRoute(postId))
                },
                onFavoritesClick = {
                    navController.navigate(NavRoutes.Favorites.route)
                }
            )
        }

        composable(
            route = NavRoutes.PostDetail.route,
            arguments = listOf(navArgument("postId") { type = NavType.IntType })
            ) { backStackEntry ->
            val postId = backStackEntry.arguments?.getInt("postId") ?: return@composable
            PostDetailScreen(
                postId = postId,
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(NavRoutes.Favorites.route) {
            FavoritesScreen(
                viewModel = viewModel,
                onPostClick = { postId ->
                    navController.navigate(NavRoutes.PostDetail.createRoute(postId))
                    },
                onBackClick = { navController.popBackStack() }
                )

        }
    }
}
