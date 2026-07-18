package fr.atelc.postflow.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun MainScaffold(navController: NavHostController) {
    Scaffold(
        bottomBar = {
            val currentEntry by navController.currentBackStackEntryAsState()
            val currentRoute = currentEntry?.destination?.route

            NavigationBar {
                NavigationBarItem(
                    selected = currentRoute == NavRoutes.Posts.route,
                    onClick = {
                        navController.navigate(NavRoutes.Posts.route) {
                            launchSingleTop = true
                        }
                    },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Posts") },
                    label = { Text("Posts") }
                )

                NavigationBarItem(
                    selected = currentRoute == NavRoutes.Favorites.route,
                    onClick = {
                        navController.navigate(NavRoutes.Favorites.route) {
                            launchSingleTop = true
                        }
                    },
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Favoris") },
                    label = { Text("Favoris") }
                )
            }
        }
    ) { innerPadding ->
        PostsNavGraph(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
