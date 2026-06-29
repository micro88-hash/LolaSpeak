package com.lolaspeak.lolaspeak.networking.model.speak.aicontent

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
data class AiGenerateGrammarSpeakingResponse(
    val available: Boolean,
    val data: GrammarNextPractice,
    @SerializedName("exceeded_limit")
    val exceededLimit: Boolean,
    val limit: Int
)
