package com.lolaspeak.lolaspeak.networking.model.words.main

import com.google.gson.annotations.SerializedName

data class WordsUpdateDataResponse(
    @SerializedName("total_completed")
    val totalCompleted: Int,
    @SerializedName("total_today_completed")
    val totalTodayCompleted: Int,
    @SerializedName("total_in_progress")
    val totalInProgress: Int,
    @SerializedName("total_today_in_progress")
    val totalTodayInProgress: Int,
    @SerializedName("unspeakable_words_count")
    val unspeakableWordsCount: Int,
    @SerializedName("success_train_count")
    val successTrainCount: Int,
    val offsets: List<WordsOffset>
)
