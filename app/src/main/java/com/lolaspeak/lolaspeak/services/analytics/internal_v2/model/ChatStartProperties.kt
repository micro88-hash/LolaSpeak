package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class ChatStartProperties(
    @SerializedName("from_journey")
    val fromJourney: Boolean,
    val id: Int,
    val level: String,
    @SerializedName("practice_session_id")
    val practiceSessionId: String
)
