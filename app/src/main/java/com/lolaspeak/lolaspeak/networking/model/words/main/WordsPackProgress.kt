package com.lolaspeak.lolaspeak.networking.model.words.main

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
data class WordsPackProgress(
    val completed: Int,
    @SerializedName("in_progress")
    val inProgress: Int,
    val total: Int
)
