package com.lolaspeak.lolaspeak.database.entity.chatpractice

import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhrase as ChatPhraseModel

data class ChatPhrase(
    val info: ChatPhraseInfo,
    val content: ChatPhraseContent,
    val progress: ChatPhraseProgress?,
) {
    fun toModel() = ChatPhraseModel(
        id = info.id,
        isUserPhrase = info.isUserPhrase,
        contentType = info.contentType,
        pronunciation = ChatPhraseModel.Pronunciation(info.pronunciationId),
        maxMicrophoneDurationMillis = info.maxMicrophoneDurationMillis,
        content = content.toModel(),
        progress = progress?.toModel(),
    )
}
