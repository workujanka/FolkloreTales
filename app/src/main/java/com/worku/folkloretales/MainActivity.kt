package com.worku.folkloretales

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.*
import com.worku.folkloretales.ui.theme.FolkloreTalesTheme
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FolkloreTalesTheme {
                FolkloreNavHost()
            }
        }
    }
}
@Composable
fun FolkloreNavHost() {
    val navController = rememberNavController()
    val stories = StoryRepository.stories

    NavHost(navController = navController, startDestination = "welcome") {
        composable("welcome") {
            WelcomeScreen(onStartClick = {
                navController.navigate("storyList")
            })
        }
        composable("storyList") {
            StoryListScreen(navController = navController, stories = stories)
        }
        composable(
            route = "detail/{title}",
            arguments = listOf(navArgument("title") { type = NavType.StringType })
        ) { backStackEntry ->
            val encodedTitle = backStackEntry.arguments?.getString("title") ?: ""
            val decodedTitle = java.net.URLDecoder.decode(encodedTitle, Charsets.UTF_8.toString())
            StoryDetailScreen(title = decodedTitle, stories = stories)
        }
    }
}
