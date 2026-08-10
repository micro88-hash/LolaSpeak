package com.lolaspeak.lolaspeak.database.entity.chatpractice


data class ChatPhrase(
    val id: Int,
    val isUserPhrase: Boolean,
    val contentType: String,
    val content: ChatPhraseContent,
    val progress: ChatPhraseProgress?,
    val pronunciation: Pronunciation,
    val maxMicrophoneDurationMillis: Int?
) {
    data class Pronunciation(
        val id: Int,
    )
}
