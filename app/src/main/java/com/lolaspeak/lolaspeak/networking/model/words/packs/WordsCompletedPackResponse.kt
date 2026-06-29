package com.lolaspeak.lolaspeak.networking.model.words.packs

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import java.util.List
data class WordsCompletedPackResponse(
    val completed: List<WordsProgressPackItem>,
    @SerializedName("practice_available")
    val practiceAvailable: Boolean,
    @SerializedName("seconds_next_practice")
    val secondsNextPractice: Long,
    @SerializedName("success_train_count")
    val successTrainCount: Int
)
