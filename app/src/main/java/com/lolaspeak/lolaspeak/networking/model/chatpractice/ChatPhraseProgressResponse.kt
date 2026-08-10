package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.google.gson.annotations.SerializedName

data class ChatPhraseProgressResponse(
    @SerializedName("next_phrases")
    val nextPhrases: List<ChatPhrase>?,
    @SerializedName("next_answer")
    val nextAnswer: ChatPhrase?,
    val completed: Boolean,
    @SerializedName("chat_quality")
    val chatQuality: Float?
)
