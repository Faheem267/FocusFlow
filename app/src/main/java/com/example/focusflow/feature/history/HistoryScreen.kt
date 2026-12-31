package com.example.focusflow.feature.history

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.focusflow.core.ui.components.PlaceholderScreen
import com.example.focusflow.core.ui.theme.FocusFlowTheme

@Composable
fun HistoryScreen(modifier: Modifier = Modifier) {
    PlaceholderScreen(
        icon = Icons.Outlined.History,
        title = "History",
        description = "Completed focus sessions will appear here so you can review your progress over time.",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
private fun HistoryScreenPreview() {
    FocusFlowTheme {
        HistoryScreen()
    }
}
