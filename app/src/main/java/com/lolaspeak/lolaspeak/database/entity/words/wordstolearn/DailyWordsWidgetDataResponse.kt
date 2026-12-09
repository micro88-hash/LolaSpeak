package com.lolaspeak.lolaspeak.database.entity.words.wordstolearn


data class DailyWordsWidgetDataResponse(
    val word: WordsToLearnItem,
    val streaksCount: Int,
    val todayStreakActivated: Boolean
)
