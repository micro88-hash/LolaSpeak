package com.lolaspeak.lolaspeak.database.entity.chatpractice


data class ChatPhraseProgressResponse(
    val chatQuality: Float?,
    val completed: Boolean,
    val nextAnswer: ChatPhrase?,
    val nextPhrases: List<ChatPhrase>?
)
