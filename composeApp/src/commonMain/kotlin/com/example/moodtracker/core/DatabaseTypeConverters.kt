package com.example.moodtracker.core

import androidx.room.TypeConverter
import kotlinx.datetime.LocalDate

class DatabaseTypeConverters {
    @TypeConverter
    fun toLocalDate(value: String?): LocalDate? {
        return value?.let {
            LocalDate.parse(value)
        }
    }

    @TypeConverter
    fun fromLocalDate(date: LocalDate?): String? {
        return date?.toString()
    }
}
