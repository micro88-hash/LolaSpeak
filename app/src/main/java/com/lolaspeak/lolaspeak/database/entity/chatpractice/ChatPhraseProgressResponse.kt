package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.ColumnInfo

data class ChatPhraseProgressResponse(
    @ColumnInfo("chat_quality")
    val chatQuality: Float?,
    val completed: Boolean,
    @ColumnInfo("next_answer")
    val nextAnswer: ChatPhrase?,
    @ColumnInfo("next_phrases")
    val nextPhrases: List<ChatPhrase>?
)
