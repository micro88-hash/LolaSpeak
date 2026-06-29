package com.lolaspeak.lolaspeak.services.pronunciation.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult
import java.util.List
data class PronunciationResponse(
    @SerializedName("char_levels_probs")
    val charLevelsProbs: List<Float>,
    @SerializedName("chars_per_second")
    val charsPerSecond: Float,
    val fluency: Float,
    val intonation: Float,
    val pred: String,
    val result: List<PronunciationResult>
)
