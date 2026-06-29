package com.lolaspeak.lolaspeak.networking.model.words.main

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class WordsUpdateDataResponse(
    val offsets: List<WordsOffset>,
    @SerializedName("success_train_count")
    val successTrainCount: Int,
    @SerializedName("total_completed")
    val totalCompleted: Int,
    @SerializedName("total_in_progress")
    val totalInProgress: Int,
    @SerializedName("total_today_completed")
    val totalTodayCompleted: Int,
    @SerializedName("total_today_in_progress")
    val totalTodayInProgress: Int,
    @SerializedName("unspeakable_words_count")
    val unspeakableWordsCount: Int
)
