package com.example.moodtracker.core

import kotlinx.datetime.DatePeriod
import kotlinx.datetime.DayOfWeek
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.Month
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format.FormatStringsInDatetimeFormats
import kotlinx.datetime.format.byUnicodePattern
import kotlinx.datetime.isoDayNumber
import kotlinx.datetime.minus
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock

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

fun LocalDate.startOfWeek(): LocalDate {
    val dayIndex = this.dayOfWeek.isoDayNumber
    return this.minus(DatePeriod(days = dayIndex - 1))
}


fun DayOfWeek.shortNameRus() = when (this) {
    DayOfWeek.MONDAY -> "Пн"
    DayOfWeek.TUESDAY -> "Вт"
    DayOfWeek.WEDNESDAY -> "Ср"
    DayOfWeek.THURSDAY -> "Чт"
    DayOfWeek.FRIDAY -> "Пт"
    DayOfWeek.SATURDAY -> "Сб"
    DayOfWeek.SUNDAY -> "Вс"
}

fun Month.nameRus() = when (this) {
    Month.JANUARY -> "Январь"
    Month.FEBRUARY -> "Февраль"
    Month.MARCH -> "Март"
    Month.APRIL -> "Апрель"
    Month.MAY -> "Май"
    Month.JUNE -> "Июнь"
    Month.JULY -> "Июль"
    Month.AUGUST -> "Август"
    Month.SEPTEMBER -> "Сентябрь"
    Month.OCTOBER -> "Октябрь"
    Month.NOVEMBER -> "Ноябрь"
    Month.DECEMBER -> "Декабрь"
}

fun getToday() = Clock.System.now()
    .toLocalDateTime(TimeZone.currentSystemDefault())
    .date