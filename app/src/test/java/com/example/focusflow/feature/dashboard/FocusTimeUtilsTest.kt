package com.example.focusflow.feature.dashboard

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate
import java.util.Locale

class FocusTimeUtilsTest {

    @Test
    fun greetingForHour_returnsExpectedPartOfDay() {
        assertEquals("Good morning", FocusTimeUtils.greetingForHour(5))
        assertEquals("Good morning", FocusTimeUtils.greetingForHour(11))
        assertEquals("Good afternoon", FocusTimeUtils.greetingForHour(12))
        assertEquals("Good afternoon", FocusTimeUtils.greetingForHour(16))
        assertEquals("Good evening", FocusTimeUtils.greetingForHour(17))
        assertEquals("Good evening", FocusTimeUtils.greetingForHour(23))
        assertEquals("Good evening", FocusTimeUtils.greetingForHour(4))
    }

    @Test
    fun formatTimer_formatsMinutesAndSeconds() {
        assertEquals("25:00", FocusTimeUtils.formatTimer(25 * 60))
        assertEquals("01:30", FocusTimeUtils.formatTimer(90))
        assertEquals("00:00", FocusTimeUtils.formatTimer(0))
        assertEquals("00:00", FocusTimeUtils.formatTimer(-10))
    }

    @Test
    fun progressFraction_clampsToZeroAndOne() {
        assertEquals(0.25f, FocusTimeUtils.progressFraction(30, 120), 0.001f)
        assertEquals(1f, FocusTimeUtils.progressFraction(150, 120), 0.001f)
        assertEquals(0f, FocusTimeUtils.progressFraction(10, 0), 0.001f)
    }

    @Test
    fun formatDate_usesReadableFullDate() {
        assertEquals(
            "Thursday, December 31",
            FocusTimeUtils.formatDate(LocalDate.of(2026, 12, 31), Locale.US)
        )
    }
}
