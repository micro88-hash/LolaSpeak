package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.ColumnInfo

data class ChatPhrase(
    val id: Int,
    @ColumnInfo("is_users_phrase")
    val isUserPhrase: Boolean,
    @ColumnInfo("content_type")
    val contentType: String,
    val content: ChatPhraseContent,
    val progress: ChatPhraseProgress?,
    val pronunciation: Pronunciation,
    @ColumnInfo("max_microphone_duration_millis")
    val maxMicrophoneDurationMillis: Int?
) {
    data class Pronunciation(
        val id: Int,
    )
}
