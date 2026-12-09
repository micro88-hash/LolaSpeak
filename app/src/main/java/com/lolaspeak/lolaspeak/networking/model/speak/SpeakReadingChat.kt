package com.lolaspeak.lolaspeak.networking.model.speak


data class SpeakReadingChat(
    val id: Int,
    val title: String,
    val cover: String?,
    val available: Boolean,
    val partner: SpeakReadingChatPartner,
    val completed: Boolean,
    val level: String       //BEGINNER, INTERMEDIATE ADVANCED, GUIDED_SPEAKING
)
