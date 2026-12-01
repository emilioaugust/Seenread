package com.emilioaugust.seenread.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.emilioaugust.seenread.data.viewmodel.BookmarkViewModel
import com.emilioaugust.seenread.data.viewmodel.SettingsViewModel
import com.emilioaugust.seenread.ui.enums.Screen

@Composable
fun NavScreen(viewModel: BookmarkViewModel, settingsViewModel: SettingsViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Recent.route) {

        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onNavigateTo = { navController.navigate(Screen.Recent.route) },
                onNavigateToAbout = { navController.navigate(Screen.About.route) }
            )
        }

        composable(Screen.Recent.route) {
            TabsScreen(navController, viewModel, settingsViewModel) { id ->
                navController.navigate("bookmark_detail/$id")
            }
        }
        composable(Screen.Library.route) {
            TabsScreen(navController, viewModel, settingsViewModel) { id ->
                navController.navigate("bookmark_detail/$id")
            }
        }
        composable(Screen.Settings.route) {
            TabsScreen(navController, viewModel, settingsViewModel) { id ->
                navController.navigate("bookmark_detail/$id")
            }
        }


        composable(Screen.Add.route) {
            AddScreen(viewModel, onBack = { navController.popBackStack() })
        }
        composable("bookmark_detail/{bookmarkId}") { entry ->
            val bookmarkId = entry.arguments?.getString("bookmarkId").toString()
            DetailScreen(
                bookmarkId, viewModel, settingsViewModel, navController,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.About.route) {
            AboutScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Archive.route) {
            ArchiveScreen(
                navController, viewModel, settingsViewModel,
                onBack = { navController.popBackStack() },
                onNavigateToDetails = { id -> navController.navigate("bookmark_detail/$id") }
            )
        }
        composable(Screen.Favorite.route) {
            FavoritesScreen(
                navController, viewModel, settingsViewModel,
                onBack = { navController.popBackStack() },
                onNavigateToDetails = { id -> navController.navigate("bookmark_detail/$id") }
            )
        }
        composable(Screen.Review.route) {
            ReviewScreen(navController, viewModel, settingsViewModel)
        }
        composable("browser/{bookmarkId}") { entry ->
            val id = entry.arguments?.getString("bookmarkId") ?: return@composable
            BrowserScreen(bookmarkId = id, onBack = { navController.popBackStack() }, viewModel)
        }
    }
}