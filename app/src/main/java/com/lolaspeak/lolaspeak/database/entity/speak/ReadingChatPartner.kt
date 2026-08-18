package com.lolaspeak.lolaspeak.database.entity.speak

import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPartner as ReadingChatPartnerModel

data class ReadingChatPartner(
    val partner: ReadingChatPartnerInfo,
    val chats: List<ReadingChatWithProgress>,
) {
    // This is an api error. we should calc ourselves based on English level
    val completedChatsCount: Int get() = chats.sumOf { it.progress.count { it.completed } }
    val started: Boolean get() = chats.any { it.progress.isNotEmpty() }

    fun toModel() = ReadingChatPartnerModel(
        id = partner.id,
        name = partner.name,
        description = partner.description,
        cover = partner.cover,
        chats = chats.map { it.toModel() },
        completedChatsCount = completedChatsCount,
        started = started,
    )
}
