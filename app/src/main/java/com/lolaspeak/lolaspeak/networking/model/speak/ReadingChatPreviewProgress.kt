package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
data class ReadingChatPreviewProgress(
    val completed: Boolean,
    @SerializedName("english_level")
    val englishLevel: String,
    @SerializedName("is_guided_speaking")
    val isGuidedSpeaking: Boolean,
    val quality: Float
)
