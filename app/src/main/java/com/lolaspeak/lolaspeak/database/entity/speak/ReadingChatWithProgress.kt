package com.lolaspeak.lolaspeak.database.entity.speak

import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreview as ReadingChatPreviewModel


data class ReadingChatWithProgress(
    val chat: ReadingChat,
    val progress: List<ReadingChatProgress>,
) {
    fun toModel() = ReadingChatPreviewModel(
        id = chat.id,
        title = chat.title,
        cover = chat.cover,
        preview = chat.preview,
        previewFirstFrame = chat.previewFirstFrame,
        available = chat.available,
        progress = progress.map { it.toModel() },
    )
}
