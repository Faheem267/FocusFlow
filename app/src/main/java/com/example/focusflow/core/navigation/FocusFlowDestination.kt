package com.example.focusflow.core.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.ui.graphics.vector.ImageVector

enum class FocusFlowDestination(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    HOME("home", "Home", Icons.Outlined.Home),
    TASKS("tasks", "Tasks", Icons.Outlined.TaskAlt),
    HISTORY("history", "History", Icons.Outlined.History),
    SETTINGS("settings", "Settings", Icons.Outlined.Settings);

    companion object {
        fun fromRoute(route: String?): FocusFlowDestination =
            entries.firstOrNull { it.route == route } ?: HOME
    }
}
