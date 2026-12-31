package com.example.focusflow.feature.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.focusflow.core.ui.Spacing
import com.example.focusflow.core.ui.components.EmptyStateCard
import com.example.focusflow.core.ui.components.SectionHeader
import com.example.focusflow.core.ui.theme.FocusFlowTheme
import com.example.focusflow.feature.focus.FocusTimerCard

@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    DashboardContent(
        uiState = uiState,
        onStartFocusClick = viewModel::onStartFocusClicked,
        modifier = modifier
    )
}

@Composable
private fun DashboardContent(
    uiState: DashboardUiState,
    onStartFocusClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 600.dp)
                .padding(PaddingValues(Spacing.Lg)),
            verticalArrangement = Arrangement.spacedBy(Spacing.Lg)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(Spacing.Xs)) {
                Text(
                    text = uiState.greeting,
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = uiState.dateLabel,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            FocusSummaryCard(
                todayFocusMinutes = uiState.todayFocusMinutes,
                completedSessions = uiState.completedSessions,
                dailyGoalMinutes = uiState.dailyGoalMinutes,
                progress = uiState.dailyGoalProgress
            )

            FocusTimerCard(
                formattedDuration = uiState.formattedTimer,
                onStartFocus = onStartFocusClick
            )

            Column(verticalArrangement = Arrangement.spacedBy(Spacing.Sm)) {
                SectionHeader(title = "Today's tasks")
                if (uiState.tasks.isEmpty()) {
                    EmptyStateCard(
                        icon = Icons.Outlined.Checklist,
                        title = "No tasks yet",
                        description = "Your tasks for today will appear here."
                    )
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.Sm)) {
                        uiState.tasks.forEach { task ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surface
                                )
                            ) {
                                Text(
                                    text = task.title,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(Spacing.Md)
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(Spacing.Sm))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DashboardContentPreview() {
    FocusFlowTheme {
        DashboardContent(
            uiState = DashboardUiState(
                greeting = "Good morning",
                dateLabel = "Thursday, December 31",
                todayFocusMinutes = 25,
                completedSessions = 1,
                dailyGoalMinutes = 120,
                timerSeconds = 25 * 60
            ),
            onStartFocusClick = {}
        )
    }
}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun DashboardContentDarkPreview() {
    FocusFlowTheme(darkTheme = true) {
        DashboardContent(
            uiState = DashboardUiState(
                greeting = "Good evening",
                dateLabel = "Thursday, December 31",
                todayFocusMinutes = 25,
                completedSessions = 1,
                dailyGoalMinutes = 120,
                timerSeconds = 25 * 60
            ),
            onStartFocusClick = {}
        )
    }
}
