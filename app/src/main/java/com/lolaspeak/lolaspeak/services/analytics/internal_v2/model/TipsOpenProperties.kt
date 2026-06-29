package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class TipsOpenProperties(
    @SerializedName("episode_id")
    val episodeId: Integer,
    @SerializedName("from_journey")
    val fromJourney: Boolean,
    val ids: List<Integer>,
    @SerializedName("practice_session_id")
    val practiceSessionId: String
)
