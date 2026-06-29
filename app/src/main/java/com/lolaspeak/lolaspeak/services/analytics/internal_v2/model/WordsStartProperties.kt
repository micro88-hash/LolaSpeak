package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class WordsStartProperties(
    @SerializedName("practice_session_id")
    val practiceSessionId: String,
    val source: WordsStartSource,
    @SerializedName("topic_id")
    val topicId: Integer
)
