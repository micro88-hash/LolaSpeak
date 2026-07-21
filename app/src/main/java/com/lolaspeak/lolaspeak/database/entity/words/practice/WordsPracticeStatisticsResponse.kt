package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsProgressPackItem

data class WordsPracticeStatisticsResponse(
    val completed: List<WordsProgressPackItem>,
    @ColumnInfo("in_progress")
    val inProgress: List<WordsProgressPackItem>,
    val percent: Int,
    @ColumnInfo("success_train_count")
    val successTrainCount: Int,
    @ColumnInfo("total_completed")
    val totalCompleted: Int,
    @ColumnInfo("total_in_progress")
    val totalInProgress: Int,
    @ColumnInfo("speakable_total_in_progress")
    val wordsInProgressTotal: Int,
    @ColumnInfo("speakable_total_completed")
    val wordsLearnedTotal: Int
)
