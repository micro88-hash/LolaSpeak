package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

data class GeneratedAiContentResponse(
    val contentType: String?,
    val content: GeneratedAiContent?,
    val available: Boolean,
    val exceededLimit: Boolean,
    val limit: Int
)
