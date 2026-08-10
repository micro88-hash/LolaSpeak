package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

data class GeneratedAiContentResponse(
    val available: Boolean,
    val content: GeneratedAiContent?,
    val contentType: String?,
    val exceededLimit: Boolean,
    val limit: Int
)
