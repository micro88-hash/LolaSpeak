package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class PronunciationCloseProperties(
    @SerializedName("completion_rate")
    val completionRate: Float,
    @SerializedName("practice_session_id")
    val practiceSessionId: String,
    val quality: Float
)
