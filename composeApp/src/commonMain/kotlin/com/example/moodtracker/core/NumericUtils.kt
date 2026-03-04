package com.example.moodtracker.core

fun createRange(min: Float, max: Float, rangeSize: Int): List<Float> {
    val step = (max - min) / (rangeSize - 1)

    return List(rangeSize) { index ->
        (max - step * index)
    }
}