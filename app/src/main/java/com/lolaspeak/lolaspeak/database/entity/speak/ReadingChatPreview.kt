package com.lolaspeak.lolaspeak.database.entity.speak


data class ReadingChatPreview(
    val available: Boolean,
    val cover: String?,
    val id: Int,
    val preview: String?,
    val previewFirstFrame: String?,
    val progress: List<ReadingChatPreviewProgress>,
    val title: String
)
