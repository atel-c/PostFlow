package fr.atelc.postflow.ui.navigation


sealed class NavRoutes(val route: String) {
    data object Posts : NavRoutes("posts")
    data object PostDetail : NavRoutes("post_detail/{postId}"){
        fun createRoute(postId: Int) = "post_detail/$postId"
        }
    data object Favorites : NavRoutes("favorites")
}
