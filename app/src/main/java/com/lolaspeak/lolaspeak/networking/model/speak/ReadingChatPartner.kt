package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class ReadingChatPartner(
    val chats: List<ReadingChatPreview>,
    @SerializedName("completed_chats_count")
    val completedChatsCount: Int,
    val cover: String,
    val description: String,
    val id: Int,
    val name: String,
    val started: Boolean
)
