package com.lolaspeak.lolaspeak.networking.model.speak

import com.google.gson.annotations.SerializedName

data class ReadingChatPreview(
    val id: Int,
    val title: String,
    val cover: String?,
    val preview: String?,
    @SerializedName("preview_first_frame")
    val previewFirstFrame: String?,
    val progress: List<ReadingChatPreviewProgress>,
    val available: Boolean
)
