package com.lolaspeak.lolaspeak.database.entity.words.wordstolearn

import androidx.room.ColumnInfo

data class DailyWordsWidgetDataResponse(
    val word: WordsToLearnItem,
    @ColumnInfo("streaks_count")
    val streaksCount: Int,
    @ColumnInfo("today_streak_activated")
    val todayStreakActivated: Boolean
)
