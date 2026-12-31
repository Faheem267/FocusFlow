package com.example.focusflow.feature.dashboard

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset
import java.util.Locale

class DashboardViewModelTest {

    private val fixedClock: Clock = Clock.fixed(
        Instant.parse("2026-12-31T10:15:00Z"),
        ZoneOffset.UTC
    )

    @Test
    fun initialUiState_usesClockForGreetingAndDate() {
        val viewModel = DashboardViewModel(clock = fixedClock)

        val state = viewModel.uiState.value
        assertEquals("Good morning", state.greeting)
        assertEquals(
            FocusTimeUtils.formatDate(java.time.LocalDate.of(2026, 12, 31), Locale.getDefault()),
            state.dateLabel
        )
    }

    @Test
    fun initialUiState_containsSampleSummaryAndNoTasks() {
        val viewModel = DashboardViewModel(clock = fixedClock)

        val state = viewModel.uiState.value
        assertEquals(25, state.todayFocusMinutes)
        assertEquals(1, state.completedSessions)
        assertEquals(120, state.dailyGoalMinutes)
        assertEquals(25f / 120f, state.dailyGoalProgress, 0.001f)
        assertEquals("25:00", state.formattedTimer)
        assertTrue(state.tasks.isEmpty())
    }

    @Test
    fun onStartFocusClicked_doesNotChangePlaceholderTimer() {
        val viewModel = DashboardViewModel(clock = fixedClock)
        val before = viewModel.uiState.value

        viewModel.onStartFocusClicked()

        assertEquals(before, viewModel.uiState.value)
    }
}
