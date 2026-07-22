package com.lolaspeak.lolaspeak.modules.readingchats.model

import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPartner

data class ChatPartnerItem(
    val id: Int,
    val name: String,
    val description: String,
    val cover: String,
    val chats: List<ChatPreviewItem>,
    val completedChatsCount: Int,
    val started: Boolean,
    var selected: Boolean = false
) {
    constructor(model: ReadingChatPartner) : this(
        id = model.id,
        name = model.name,
        description = model.description ?: "",
        cover = model.cover ?: "",
        chats = model.chats.map { ChatPreviewItem(it) },
        completedChatsCount = model.completedChatsCount,
        started = model.started
    )

    constructor(id: Int) : this(
        id = id,
        name = "",
        description = "",
        cover = "",
        chats = emptyList(),
        completedChatsCount = 0,
        started = false
    )
}
