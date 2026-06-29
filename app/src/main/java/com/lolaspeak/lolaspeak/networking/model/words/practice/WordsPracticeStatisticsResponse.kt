package com.lolaspeak.lolaspeak.networking.model.words.practice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem
import io.sentry.profilemeasurements.ProfileMeasurement
import java.util.List
data class WordsPracticeStatisticsResponse(
    val completed: List<WordsProgressPackItem>,
    @SerializedName("in_progress")
    val inProgress: List<WordsProgressPackItem>,
    val percent: Int,
    @SerializedName("success_train_count")
    val successTrainCount: Int,
    @SerializedName("total_completed")
    val totalCompleted: Int,
    @SerializedName("total_in_progress")
    val totalInProgress: Int,
    @SerializedName("speakable_total_in_progress")
    val wordsInProgressTotal: Int,
    @SerializedName("speakable_total_completed")
    val wordsLearnedTotal: Int
)
