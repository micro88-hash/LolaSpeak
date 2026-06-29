package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class WordsFinishProperties(
    @SerializedName("practice_session_id")
    val practiceSessionId: String,
    val quality: Float,
    @SerializedName("words_learned_ids")
    val wordsLearnedIds: List<Integer>
)
