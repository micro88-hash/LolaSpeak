package com.lolaspeak.lolaspeak.modules.readingchats.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
import kotlin.collections.CollectionsKt
data class ChatPartnerItem(
    val chats: List<ChatPreviewItem>,
    val completedChatsCount: Int,
    val cover: String,
    val description: String,
    val id: Int,
    val name: String,
    val started: Boolean
)
