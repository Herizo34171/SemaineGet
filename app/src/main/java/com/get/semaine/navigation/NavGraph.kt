package com.get.semaine.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.*
import androidx.navigation.compose.*
import com.get.semaine.presentation.ui.screen.*
import com.get.semaine.presentation.viewmodel.EventViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    onToggleTheme: () -> Unit = {},
    isDark: Boolean = false,
    viewModel: EventViewModel = hiltViewModel()
) {
    NavHost(navController, Screen.Home.route, modifier) {
        composable(Screen.Home.route) {
            HomeScreen(viewModel, isDark, onToggleTheme,
                onEventClick = {
                    viewModel.selectEvent(it)
                    navController.navigate(Screen.EventDetail.createRoute(it.id))
                },
                onLoginClick = { navController.navigate(Screen.Login.route) }
            )
        }
        composable(Screen.EventDetail.route,
            listOf(navArgument("eventId") { type = NavType.IntType })) {
            EventDetailScreen(viewModel) { navController.popBackStack() }
        }
        composable(Screen.Login.route) {
            LoginScreen(viewModel,
                onLoginSuccess = { navController.popBackStack() },
                onBack = { navController.popBackStack() })
        }
    }
}