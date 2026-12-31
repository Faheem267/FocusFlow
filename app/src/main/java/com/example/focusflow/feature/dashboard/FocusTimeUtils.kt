package com.example.focusflow.feature.dashboard

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

object FocusTimeUtils {

    fun greetingForHour(hour: Int): String = when (hour) {
        in 5..11 -> "Good morning"
        in 12..16 -> "Good afternoon"
        else -> "Good evening"
    }

    fun formatTimer(seconds: Int): String {
        val safeSeconds = seconds.coerceAtLeast(0)
        val minutes = safeSeconds / 60
        val remainingSeconds = safeSeconds % 60
        return String.format(Locale.US, "%02d:%02d", minutes, remainingSeconds)
    }

    fun progressFraction(completed: Int, goal: Int): Float =
        if (goal <= 0) 0f else (completed.toFloat() / goal.toFloat()).coerceIn(0f, 1f)

    fun formatDate(date: LocalDate, locale: Locale = Locale.getDefault()): String =
        DateTimeFormatter.ofPattern("EEEE, MMMM d", locale).format(date)
}
