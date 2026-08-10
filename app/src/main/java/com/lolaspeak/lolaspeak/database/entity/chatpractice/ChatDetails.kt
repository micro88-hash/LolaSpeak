package com.lolaspeak.lolaspeak.database.entity.chatpractice


data class ChatDetails(
    val id: Int,
    val isUserPhraseMap: List<Boolean>?,
    val next: ChatPhrase?,
    val partner: ChatDetailsPartner,
    val phrases: List<ChatPhrase>,
    val started: Boolean,
    val theme: String?,
    val title: String,
    val totalPhrasesCount: Int
)
