package com.lolaspeak.lolaspeak.database.entity.inbox


data class InboxPreviewData(
    val id: Int,
    val name: String,
    val cover: String?,
    val description: String?,
    val viewed: Boolean
)
