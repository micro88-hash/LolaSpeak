package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class GrammarTestItem(
    @SerializedName("correct_answer")
    val correctAnswer: String,
    val id: Int,
    val options: List<GrammarTestItemOption>,
    val question: String,
    val type: GrammarTestItemType
)
