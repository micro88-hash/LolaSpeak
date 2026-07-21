package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

import androidx.room.ColumnInfo

data class GeneratedAiContentResponse(
    val available: Boolean,
    val content: GeneratedAiContent?,
    @ColumnInfo("content_type")
    val contentType: String?,
    @ColumnInfo("exceeded_limit")
    val exceededLimit: Boolean,
    val limit: Int
)
