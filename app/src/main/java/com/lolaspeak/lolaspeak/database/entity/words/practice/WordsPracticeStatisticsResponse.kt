package com.lolaspeak.lolaspeak.database.entity.words.practice

import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsProgressPackItem

data class WordsPracticeStatisticsResponse(
    val completed: List<WordsProgressPackItem>,
    val inProgress: List<WordsProgressPackItem>,
    val percent: Int,
    val successTrainCount: Int,
    val totalCompleted: Int,
    val totalInProgress: Int,
    val wordsInProgressTotal: Int,
    val wordsLearnedTotal: Int
)
