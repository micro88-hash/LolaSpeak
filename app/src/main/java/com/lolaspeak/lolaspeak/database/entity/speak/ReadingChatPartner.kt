package com.lolaspeak.lolaspeak.database.entity.speak


data class ReadingChatPartner(
    val id: Int,
    val name: String,
    val description: String?,
    val cover: String?,
    val chats: List<ReadingChatPreview>,
    val completedChatsCount: Int,
    val started: Boolean
)
