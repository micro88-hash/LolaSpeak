package com.lolaspeak.lolaspeak.database.entity.chatpractice


data class ChatDetails(
    val id: Int,
    val title: String,
    val partner: ChatDetailsPartner,
    val started: Boolean,
    val next: ChatPhrase?,
    val phrases: List<ChatPhrase>,
    val totalPhrasesCount: Int,
    val isUserPhraseMap: List<Boolean>?,
    val theme: String?
)
