package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import java.util.List
data class PhrasePack(
    val available: Boolean,
    val categories: List<Integer>,
    val completed: Boolean,
    @SerializedName("completed_phrases_count")
    val completedPhrasesCount: Int,
    val cover: String,
    val description: String,
    val id: Int,
    val level: String,
    @SerializedName("phrases_count")
    val phrasesCount: Int,
    val title: String
)
