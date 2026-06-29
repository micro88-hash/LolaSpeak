package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class FreeSpeakingHintRequest(
    val message: String,
    val task: String,
    @SerializedName("topic_id")
    val topicId: Int
)
