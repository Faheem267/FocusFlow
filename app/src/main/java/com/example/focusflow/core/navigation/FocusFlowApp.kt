package com.example.focusflow.core.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

@Composable
fun FocusFlowApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val selectedDestination = FocusFlowDestination.fromRoute(backStackEntry?.destination?.route)

    Scaffold(
        modifier = modifier,
        bottomBar = {
            FocusFlowBottomNavigation(
                selectedDestination = selectedDestination,
                onDestinationSelected = { destination ->
                    navController.navigate(destination.route) {
                        popUpTo(FocusFlowDestination.HOME.route) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    ) { innerPadding ->
        FocusFlowNavHost(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
