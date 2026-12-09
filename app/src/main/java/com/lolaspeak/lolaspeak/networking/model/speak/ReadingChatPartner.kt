package com.lolaspeak.lolaspeak.networking.model.speak

import com.google.gson.annotations.SerializedName

data class ReadingChatPartner(
    val id: Int,
    val name: String,
    val description: String?,
    val cover: String?,
    val chats: List<ReadingChatPreview>,
    @SerializedName("completed_chats_count")
    val completedChatsCount: Int,
    val started: Boolean
)
