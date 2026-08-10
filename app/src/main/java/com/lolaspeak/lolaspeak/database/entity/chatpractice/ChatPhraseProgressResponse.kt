package com.lolaspeak.lolaspeak.database.entity.chatpractice


data class ChatPhraseProgressResponse(
    val nextPhrases: List<ChatPhrase>?,
    val nextAnswer: ChatPhrase?,
    val completed: Boolean,
    val chatQuality: Float?
)
