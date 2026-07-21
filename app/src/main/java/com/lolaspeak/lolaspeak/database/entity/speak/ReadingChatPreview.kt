package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.ColumnInfo

data class ReadingChatPreview(
    val available: Boolean,
    val cover: String?,
    val id: Int,
    val preview: String?,
    @ColumnInfo("preview_first_frame")
    val previewFirstFrame: String?,
    val progress: List<ReadingChatPreviewProgress>,
    val title: String
)
