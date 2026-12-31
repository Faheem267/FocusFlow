package com.example.focusflow.feature.dashboard

import java.time.Clock
import java.time.ZonedDateTime

data class DashboardUiState(
    val greeting: String,
    val dateLabel: String,
    val todayFocusMinutes: Int,
    val completedSessions: Int,
    val dailyGoalMinutes: Int,
    val timerSeconds: Int,
    val tasks: List<DashboardTask> = emptyList()
) {
    val dailyGoalProgress: Float
        get() = FocusTimeUtils.progressFraction(todayFocusMinutes, dailyGoalMinutes)

    val formattedTimer: String
        get() = FocusTimeUtils.formatTimer(timerSeconds)
}

data class DashboardTask(
    val id: Long,
    val title: String,
    val isCompleted: Boolean
)

/**
 * Presentation-only sample state for Day 1. No persistence or real session/task data exists yet.
 */
internal fun createSampleDashboardUiState(clock: Clock): DashboardUiState {
    val now: ZonedDateTime = ZonedDateTime.now(clock)
    return DashboardUiState(
        greeting = FocusTimeUtils.greetingForHour(now.hour),
        dateLabel = FocusTimeUtils.formatDate(now.toLocalDate()),
        todayFocusMinutes = 25,
        completedSessions = 1,
        dailyGoalMinutes = 120,
        timerSeconds = 25 * 60,
        tasks = emptyList()
    )
}
