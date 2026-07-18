package fr.atelc.postflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import fr.atelc.postflow.ui.navigation.MainScaffold
import fr.atelc.postflow.ui.theme.PostFlowTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PostFlowTheme {
                val navController = rememberNavController()
                MainScaffold(navController = navController)
            }
        }
    }
}
