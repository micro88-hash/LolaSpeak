package com.lolaspeak.lolaspeak.modules.custompractice.model

data class AiContentDisplayData(
    val image: String,
    val title: String,
    val type: AiContentType,
    val started: Boolean,
    val total: Int,
    val completed: Int
) {
    constructor(
        image: String,
        title: String,
        type: AiContentType
    ) : this(image, title, type, false, 0, 0)
}
