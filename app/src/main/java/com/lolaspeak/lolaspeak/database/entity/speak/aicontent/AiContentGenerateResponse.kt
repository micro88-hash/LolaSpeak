package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

import androidx.room.ColumnInfo

data class AiContentGenerateResponse(
    @ColumnInfo("exceeded_limit")
    val exceededLimit: Boolean,
    val limit: Int,
    val ok: Boolean
)
