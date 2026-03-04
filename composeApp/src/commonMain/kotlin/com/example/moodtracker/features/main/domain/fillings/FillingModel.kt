package com.example.moodtracker.features.main.domain.fillings

import com.example.moodtracker.features.main.data.local.filling.FillingDbModel
import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class FillingModel(
    val filling: String,
    val aiAdvice: String? = null,
    val date: LocalDate,
)

@OptIn(ExperimentalUuidApi::class)
fun FillingModel.toFillingDbModel() = FillingDbModel(
    id = Uuid.random().toString(),
    filling = filling,
    aiAdvice = aiAdvice,
    date = date,
)
