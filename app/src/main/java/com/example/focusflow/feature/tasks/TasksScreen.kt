package com.example.focusflow.feature.tasks

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.focusflow.core.ui.components.PlaceholderScreen
import com.example.focusflow.core.ui.theme.FocusFlowTheme

@Composable
fun TasksScreen(modifier: Modifier = Modifier) {
    PlaceholderScreen(
        icon = Icons.Outlined.Checklist,
        title = "Tasks",
        description = "Your tasks will appear here so you can organize your work before starting a focus session.",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
private fun TasksScreenPreview() {
    FocusFlowTheme {
        TasksScreen()
    }
}
