package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.ColumnInfo

data class ReadingChatPartner(
    val chats: List<ReadingChatPreview>,
    @ColumnInfo("completed_chats_count")
    val completedChatsCount: Int,
    val cover: String?,
    val description: String?,
    val id: Int,
    val name: String,
    val started: Boolean
)
