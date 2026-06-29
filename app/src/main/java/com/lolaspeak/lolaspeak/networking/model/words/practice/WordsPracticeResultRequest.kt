package com.lolaspeak.lolaspeak.networking.model.words.practice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class WordsPracticeResultRequest(
    @SerializedName("mistake_total")
    val mistakeTotal: Integer,
    @SerializedName("train_total")
    val trainTotal: Int,
    val word: Int
)
