package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class LexicalTestItemOption(
    @SerializedName("correct_position")
    val correctPosition: Integer,
    val id: Int,
    val image: String,
    @SerializedName("is_correct")
    val isCorrect: Boolean,
    val word: String
)
