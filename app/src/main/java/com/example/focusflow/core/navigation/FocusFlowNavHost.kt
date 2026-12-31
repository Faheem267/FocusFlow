package com.example.focusflow.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.focusflow.feature.dashboard.DashboardScreen
import com.example.focusflow.feature.history.HistoryScreen
import com.example.focusflow.feature.settings.SettingsScreen
import com.example.focusflow.feature.tasks.TasksScreen

@Composable
fun FocusFlowNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = FocusFlowDestination.HOME.route,
        modifier = modifier
    ) {
        composable(FocusFlowDestination.HOME.route) {
            DashboardScreen()
        }
        composable(FocusFlowDestination.TASKS.route) {
            TasksScreen()
        }
        composable(FocusFlowDestination.HISTORY.route) {
            HistoryScreen()
        }
        composable(FocusFlowDestination.SETTINGS.route) {
            SettingsScreen()
        }
    }
}
