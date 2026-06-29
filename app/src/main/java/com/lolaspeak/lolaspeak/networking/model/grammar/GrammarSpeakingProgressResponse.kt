package com.lolaspeak.lolaspeak.networking.model.grammar

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import java.util.List
data class GrammarSpeakingProgressResponse(
    val completed: Boolean,
    @SerializedName("next_answer")
    val nextAnswer: GrammarSpeakingPhrase,
    @SerializedName("next_phrases")
    val nextPhrases: List<GrammarSpeakingPhrase>
)
