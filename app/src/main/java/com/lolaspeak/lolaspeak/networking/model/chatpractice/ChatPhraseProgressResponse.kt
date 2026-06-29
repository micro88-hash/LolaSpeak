package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import java.util.List
data class ChatPhraseProgressResponse(
    @SerializedName("chat_quality")
    val chatQuality: Float,
    val completed: Boolean,
    @SerializedName("next_answer")
    val nextAnswer: ChatPhrase,
    @SerializedName("next_phrases")
    val nextPhrases: List<ChatPhrase>
)
