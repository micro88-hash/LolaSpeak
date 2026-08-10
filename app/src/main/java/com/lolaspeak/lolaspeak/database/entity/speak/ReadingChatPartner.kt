package com.lolaspeak.lolaspeak.database.entity.speak


data class ReadingChatPartner(
    val chats: List<ReadingChatPreview>,
    val completedChatsCount: Int,
    val cover: String?,
    val description: String?,
    val id: Int,
    val name: String,
    val started: Boolean
)
