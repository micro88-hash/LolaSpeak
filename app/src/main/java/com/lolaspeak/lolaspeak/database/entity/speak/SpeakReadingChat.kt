package com.lolaspeak.lolaspeak.database.entity.speak


data class SpeakReadingChat(
    val available: Boolean,
    val completed: Boolean,
    val cover: String?,
    val id: Int,
    val level: String,
    val partner: SpeakReadingChatPartner,
    val theme: String,
    val title: String
)
