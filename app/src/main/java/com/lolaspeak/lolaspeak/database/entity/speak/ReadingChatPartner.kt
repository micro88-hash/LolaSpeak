package com.lolaspeak.lolaspeak.database.entity.speak


data class ReadingChatPartner(
    val partner: ReadingChatPartnerInfo,
    val chats: List<ReadingChatWithProgress>,
) {
    // This is an api error. we should calc ourselves based on English level
    val completedChatsCount: Int get() = chats.sumOf { it.progress.count { it.completed } }
    val started: Boolean get() = chats.any { it.progress.isNotEmpty() }
}
