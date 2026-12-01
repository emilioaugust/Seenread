package com.emilioaugust.seenread.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardBackspace
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardBackspace
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.emilioaugust.seenread.R
import com.emilioaugust.seenread.data.viewmodel.BookmarkViewModel
import com.emilioaugust.seenread.data.viewmodel.SettingsViewModel
import com.emilioaugust.seenread.ui.commons.BottomBarNavigation
import com.emilioaugust.seenread.ui.commons.TopBarMenu
import com.emilioaugust.seenread.ui.enums.Screen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TabsScreen(
    navController: NavController,
    viewModel: BookmarkViewModel,
    settingsViewModel: SettingsViewModel,
    onNavigateToDetails: (String) -> Unit,
) {
    val tabs = listOf(Screen.Recent, Screen.Library, Screen.Settings)
    val tabsForFAB = listOf(Screen.Recent, Screen.Library)
    val pagerState = rememberPagerState(initialPage = 0) { tabs.size }
    val scope = rememberCoroutineScope()

    LaunchedEffect(pagerState.currentPage) {
        val route = tabs[pagerState.currentPage].route
        if (navController.currentDestination?.route != route) {
            navController.navigate(route) {
                launchSingleTop = true
                popUpTo(Screen.Recent.route) { saveState = true }
                restoreState = true
            }
        }
    }

    Scaffold(
        topBar = {
            when (tabs[pagerState.currentPage]) {
                Screen.Recent -> TopAppBar(
                    title = {
                        Text(
                            text = stringResource(R.string.recent),
                            color = MaterialTheme.colorScheme.tertiary,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.headlineSmall
                        )
                    },
                    actions = {
                        TopBarMenu(
                            onArchiveClick = { navController.navigate(Screen.Archive.route) },
                            onFavoritesClick = { navController.navigate(Screen.Favorite.route) },
                            onReviewClick = { navController.navigate(Screen.Review.route) }
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background
                    )
                )
                Screen.Library -> {
                    TopAppBar(
                        title = {
                            Text(
                                text = stringResource(R.string.library),
                                color = MaterialTheme.colorScheme.tertiary,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.headlineSmall
                            )
                        },
                        actions = {
                            TopBarMenu(
                                onArchiveClick = { navController.navigate(Screen.Archive.route) },
                                onFavoritesClick = { navController.navigate(Screen.Favorite.route) },
                                onReviewClick = { navController.navigate(Screen.Review.route) }
                            )
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background
                        )
                    )
                }
                Screen.Settings -> {
                    TopAppBar(
                        title = {
                            Text(
                                text = stringResource(R.string.settings),
                                color = MaterialTheme.colorScheme.tertiary,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.headlineSmall,
                            )
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background
                        )
                    )
                }
                else -> {}
            }
        },
        bottomBar = {
            BottomBarNavigation(
                selectedIndex = pagerState.currentPage,
                onTabSelected = { index -> scope.launch { pagerState.animateScrollToPage(index) } }
            )
        },
        floatingActionButton = {
            if (tabs[pagerState.currentPage] in tabsForFAB) {
                FloatingActionButton(
                    onClick = { navController.navigate(Screen.Add.route) },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = Color.White,
                    modifier = Modifier.offset(y = (-16).dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Import image")
                }
            }
        },
        floatingActionButtonPosition = FabPosition.End,
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) { page ->
            when (tabs[page]) {
                Screen.Recent -> RecentScreen(
                    viewModel = viewModel,
                    settingsViewModel = settingsViewModel,
                    onNavigateToDetails = onNavigateToDetails,
                    onNavigateToBrowser = { id -> navController.navigate("browser/$id") }
                )
                Screen.Library -> LibraryScreen(
                    viewModel = viewModel,
                    settingsViewModel = settingsViewModel,
                    onNavigateToDetails = onNavigateToDetails,
                    onNavigateToBrowser = { id -> navController.navigate("browser/$id") }
                )
                Screen.Settings -> SettingsScreen(
                    settingsViewModel = settingsViewModel,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onNavigateToAbout = { navController.navigate(Screen.About.route) }
                )
                else -> {}
            }
        }
    }
}