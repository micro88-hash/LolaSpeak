package com.lolaspeak.lolaspeak.database.entity.chatpractice

import com.lolaspeak.lolaspeak.database.entity.speak.ReadingChatPartnerInfo
import com.lolaspeak.lolaspeak.database.entity.speak.ReadingChat
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetailsPartner

data class ReadingChatDetails(
    val chat: ReadingChat,
    val partner: ReadingChatPartnerInfo?,
    val difficulty: ChatDifficulty,
    val phrases: List<ChatPhrase>
) {
    fun toModel(): ChatDetails {
        val noPassedIndex = phrases.indexOfFirst { it.info.isUserPhrase && it.progress == null }
        val passedPhrases = if (noPassedIndex == -1) phrases else phrases.subList(0, noPassedIndex)
        val nextPhrase = if (noPassedIndex == -1) phrases.firstOrNull() else phrases.getOrNull(noPassedIndex)

        return ChatDetails(
            id = chat.id,
            title = chat.title,
            partner = ChatDetailsPartner(name = partner?.name ?: ""),
            started = phrases.any { it.progress != null },
            next = nextPhrase?.toModel(),
            phrases = passedPhrases.map{ it.toModel() },
            totalPhrasesCount = phrases.size,
            isUserPhraseMap = phrases.map { it.info.isUserPhrase },
            theme = chat.theme
        )
    }
}
