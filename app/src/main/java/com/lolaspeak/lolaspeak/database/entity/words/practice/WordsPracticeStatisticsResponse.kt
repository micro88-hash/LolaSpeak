package com.lolaspeak.lolaspeak.database.entity.words.practice

import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsProgressPackItem

data class WordsPracticeStatisticsResponse(
    val completed: List<WordsProgressPackItem>,
    val totalCompleted: Int,
    val inProgress: List<WordsProgressPackItem>,
    val totalInProgress: Int,
    val percent: Int,
    val successTrainCount: Int,
    val wordsInProgressTotal: Int,
    val wordsLearnedTotal: Int
)
