package com.lolaspeak.lolaspeak.networking.model.words.practice

import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem

data class WordsPracticeStatisticsResponse(
    val completed: List<WordsProgressPackItem>,
    @SerializedName("total_completed")
    val totalCompleted: Int,
    @SerializedName("in_progress")
    val inProgress: List<WordsProgressPackItem>,
    @SerializedName("total_in_progress")
    val totalInProgress: Int,
    val percent: Int,
    @SerializedName("success_train_count")
    val successTrainCount: Int,
    @SerializedName("speakable_total_in_progress")
    val wordsInProgressTotal: Int,
    @SerializedName("speakable_total_completed")
    val wordsLearnedTotal: Int
)
