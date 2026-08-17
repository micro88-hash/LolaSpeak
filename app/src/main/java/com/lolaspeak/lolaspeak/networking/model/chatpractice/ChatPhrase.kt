package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.google.gson.annotations.SerializedName

data class ChatPhrase(
    val id: Int,
    @SerializedName("is_users_phrase")
    val isUserPhrase: Boolean,
    @SerializedName("content_type")
    val contentType: String,
    val pronunciation: Pronunciation,
    @SerializedName("max_microphone_duration_millis")
    val maxMicrophoneDurationMillis: Int?,
    val content: ChatPhraseContent,
    val progress: ChatPhraseProgress?,
) {
    data class Pronunciation(
        val id: Int,
    )
}
