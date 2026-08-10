package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

data class AiContentGenerateResponse(
    val exceededLimit: Boolean,
    val limit: Int,
    val ok: Boolean
)
