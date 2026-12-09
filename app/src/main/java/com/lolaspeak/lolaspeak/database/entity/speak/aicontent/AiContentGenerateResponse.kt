package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

data class AiContentGenerateResponse(
    val ok: Boolean,
    val exceededLimit: Boolean,
    val limit: Int
)
