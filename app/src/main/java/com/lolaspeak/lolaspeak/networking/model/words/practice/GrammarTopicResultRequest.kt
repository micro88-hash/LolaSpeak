package com.lolaspeak.lolaspeak.networking.model.words.practice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class GrammarTopicResultRequest(
    @SerializedName("exercise_item")
    val exerciseItem: Int,
    @SerializedName("mistake_total")
    val mistakeTotal: Integer,
    @SerializedName("train_total")
    val trainTotal: Int
)
