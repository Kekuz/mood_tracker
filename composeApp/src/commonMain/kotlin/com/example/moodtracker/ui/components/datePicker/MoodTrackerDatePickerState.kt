package com.example.moodtracker.ui.components.datePicker

import androidx.compose.material3.SelectableDates
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

@Composable
fun getMoodTrackerDatePickerState(currentDateTime: LocalDateTime) = rememberDatePickerState(
    yearRange = 1900..currentDateTime.year,
    selectableDates = object : SelectableDates {
        val today = currentDateTime.date

        override fun isSelectableDate(utcTimeMillis: Long): Boolean {
            val selectedDate = Instant
                .fromEpochMilliseconds(utcTimeMillis)
                .toLocalDateTime(TimeZone.currentSystemDefault())
                .date

            return selectedDate <= today
        }

        override fun isSelectableYear(year: Int): Boolean {
            return year <= today.year
        }
    }
)