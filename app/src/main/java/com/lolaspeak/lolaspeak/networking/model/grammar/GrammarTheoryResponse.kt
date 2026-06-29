package com.lolaspeak.lolaspeak.networking.model.grammar

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class GrammarTheoryResponse(
    val data: String,
    val id: Int,
    @SerializedName("next_practice")
    val nextPractice: GrammarNextPractice
)
