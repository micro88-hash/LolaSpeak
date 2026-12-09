package com.lolaspeak.lolaspeak.modules.custompractice.model

data class AiContentDisplayData(
    val image: String,
    val title: String,
    val type: AiContentType,
    val started: Boolean = false,
    val total: Int = 0,
    val completed: Int = 0
)
