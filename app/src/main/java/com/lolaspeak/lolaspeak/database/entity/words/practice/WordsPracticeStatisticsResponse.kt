package com.lolaspeak.lolaspeak.database.entity.words.practice

import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsProgressPackItemInfo

data class WordsPracticeStatisticsResponse(
    val completed: List<WordsProgressPackItemInfo>,
    val totalCompleted: Int,
    val inProgress: List<WordsProgressPackItemInfo>,
    val totalInProgress: Int,
    val percent: Int,
    val successTrainCount: Int,
    val wordsInProgressTotal: Int,
    val wordsLearnedTotal: Int
)
