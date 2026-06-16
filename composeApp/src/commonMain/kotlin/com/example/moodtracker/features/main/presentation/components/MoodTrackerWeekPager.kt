package com.example.moodtracker.features.main.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.moodtracker.core.getToday
import com.example.moodtracker.core.nameRus
import com.example.moodtracker.core.shortNameRus
import com.example.moodtracker.core.startOfWeek
import com.example.moodtracker.features.main.domain.emotion.Emotion
import com.example.moodtracker.ui.components.MoodTrackerCard
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.minus
import kotlinx.datetime.plus

@Composable
fun MoodTrackerWeekPager(
    modifier: Modifier = Modifier,
    today: LocalDate,
    emotionDateRelations: Map<LocalDate, Emotion>,
    onCurrentDateClick: () -> Unit,
    weeksBeforeCount: Int = 2,
) {
    val currentWeekStart = remember {
        today.startOfWeek()
    }

    val pagerState = rememberPagerState(
        initialPage = weeksBeforeCount,
        pageCount = { weeksBeforeCount + 1 }
    )

    val currentWeekStartDayForTitle = remember(pagerState.currentPage) {
        val offset = pagerState.currentPage - weeksBeforeCount
        currentWeekStart.plus(offset * 7, DateTimeUnit.DAY)
    }

    Column(modifier) {
        Text(
            text = currentWeekStartDayForTitle.month.nameRus(),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(start = 16.dp, bottom = 4.dp)
        )
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth()
        ) { page ->

            val weekOffset = page - weeksBeforeCount
            val weekStart = currentWeekStart.plus(
                DatePeriod(days = weekOffset * 7)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth().padding(bottom = 4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                repeat(7) { dayIndex ->
                    val date = weekStart.plus(DatePeriod(days = dayIndex))
                    val isToday = date == today

                    if (isToday) {
                        MoodTrackerCard(
                            onClick = onCurrentDateClick
                        ) {
                            DayCardBody(
                                date = date,
                                emotion = emotionDateRelations[date],
                                isToday = isToday,
                            )
                        }
                    } else {
                        MoodTrackerCard {
                            DayCardBody(
                                date = date,
                                emotion = emotionDateRelations[date],
                                isToday = isToday,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DayCardBody(
    date: LocalDate,
    emotion: Emotion?,
    isToday: Boolean,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .background(
                if (isToday) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.background
                }
            )
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        if (emotion != null) {
            EmotionImage(
                emotion = emotion,
                modifier = Modifier.padding(bottom = 2.dp).size(24.dp)
            )
        } else {
            Box(
                modifier = Modifier.padding(bottom = 2.dp).size(24.dp)
                    .border(
                        width = 1.dp,
                        color = if (isToday) {
                            MaterialTheme.colorScheme.onPrimary
                        } else {
                            MaterialTheme.colorScheme.onBackground
                        },
                        shape = CircleShape
                    )
            )
        }

        Text(
            text = date.dayOfWeek.shortNameRus(),
            style = MaterialTheme.typography.bodySmall,
            maxLines = 1,
            color = if (isToday) {
                MaterialTheme.colorScheme.onPrimary
            } else {
                MaterialTheme.colorScheme.onBackground
            },
        )

        Text(
            text = date.day.toString(),
            style = MaterialTheme.typography.titleMedium,
            maxLines = 1,
            color = if (isToday) {
                MaterialTheme.colorScheme.onPrimary
            } else {
                MaterialTheme.colorScheme.onBackground
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    MoodTrackerTheme {
        MoodTrackerWeekPager(
            today = getToday(),
            emotionDateRelations = mapOf(
                getToday().minus(DatePeriod(days = 1)) to Emotion.HAPPINESS,
                getToday().minus(DatePeriod(days = 2)) to Emotion.ANGER
            ),
            onCurrentDateClick = {}
        )
    }
}
