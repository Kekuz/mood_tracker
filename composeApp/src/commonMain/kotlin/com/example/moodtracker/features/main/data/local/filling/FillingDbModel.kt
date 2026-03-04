package com.example.moodtracker.features.main.data.local.filling

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.moodtracker.features.main.domain.fillings.FillingModel
import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Entity(
    tableName = "filling"
)
class FillingDbModel(
    @PrimaryKey
    val id: String,
    val filling: String,
    val aiAdvice: String?,
    val date: LocalDate,
)

@OptIn(ExperimentalUuidApi::class)
fun FillingDbModel.toFillingModel() = FillingModel(
    filling = filling,
    aiAdvice = aiAdvice,
    date = date,
)
