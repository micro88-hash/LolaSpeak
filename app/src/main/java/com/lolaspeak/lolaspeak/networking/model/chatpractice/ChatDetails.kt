package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.google.gson.annotations.SerializedName

data class ChatDetails(
    val id: Int,
    val title: String,
    val partner: ChatDetailsPartner,
    val started: Boolean,
    val next: ChatPhrase?,
    val phrases: List<ChatPhrase>,
    @SerializedName("total_phrases_count")
    val totalPhrasesCount: Int,
    @SerializedName("is_user_phrase_map")
    val isUserPhraseMap: List<Boolean>?,
    val theme: String?
)
