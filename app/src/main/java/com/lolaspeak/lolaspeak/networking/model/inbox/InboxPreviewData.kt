package com.lolaspeak.lolaspeak.networking.model.inbox


data class InboxPreviewData(
    val id: Int,
    val name: String,
    val cover: String?,
    val description: String?,
    val viewed: Boolean
)
