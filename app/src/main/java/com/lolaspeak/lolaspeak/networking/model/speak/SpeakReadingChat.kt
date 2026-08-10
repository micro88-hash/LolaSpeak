package com.lolaspeak.lolaspeak.networking.model.speak


data class SpeakReadingChat(
    val id: Int,
    val title: String,
    val theme: String,
    val cover: String?,
    val available: Boolean,
    val partner: SpeakReadingChatPartner,
    val completed: Boolean,
    val level: String
)
