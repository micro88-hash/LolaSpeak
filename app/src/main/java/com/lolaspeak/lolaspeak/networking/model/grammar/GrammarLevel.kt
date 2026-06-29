package com.lolaspeak.lolaspeak.networking.model.grammar

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import java.util.List
data class GrammarLevel(
    val completed: Int,
    val data: List<GrammarTopic>,
    val id: Int,
    @SerializedName("last_program")
    val lastProgram: Integer,
    val name: String,
    val total: Int
)
