package com.lolaspeak.lolaspeak.database.entity.speak


data class ReadingChatPreview(
    val id: Int,
    val title: String,
    val cover: String?,
    val preview: String?,
    val previewFirstFrame: String?,
    val progress: List<ReadingChatPreviewProgress>,
    val available: Boolean
)
