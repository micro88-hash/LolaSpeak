package com.lolaspeak.lolaspeak.modules.chatpractice.model

data class RegularChatStartData(
    val chatTitle: String,
    val partnerName: String,
    val totalPhrasesCount: Int,
    val started: Boolean,
    val isUserPhraseMap: List<Boolean>,
    val messages: List<ChatMessageItem>,
    val nextPhrase: NextPhraseItem
)
