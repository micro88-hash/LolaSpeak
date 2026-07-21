package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.ColumnInfo

data class ChatDetails(
    val id: Int,
    @ColumnInfo("is_user_phrase_map")
    val isUserPhraseMap: List<Boolean>?,
    val next: ChatPhrase?,
    val partner: ChatDetailsPartner,
    val phrases: List<ChatPhrase>,
    val started: Boolean,
    val theme: String?,
    val title: String,
    @ColumnInfo("total_phrases_count")
    val totalPhrasesCount: Int
)
