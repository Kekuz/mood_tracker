package com.example.moodtracker.core

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.format.FormatStringsInDatetimeFormats
import kotlinx.datetime.format.byUnicodePattern

const val DATE_PATTERN = "dd.MM.yyyy"

fun LocalDate.formatted(pattern: String): String {
    @OptIn(FormatStringsInDatetimeFormats::class)
    val formatter = LocalDate.Format {
        byUnicodePattern(pattern)
    }
    return formatter.format(this)
}

fun LocalDateTime.formatted(pattern: String): String {
    @OptIn(FormatStringsInDatetimeFormats::class)
    val formatter = LocalDateTime.Format {
        byUnicodePattern(pattern)
    }
    return formatter.format(this)
}