package com.lolaspeak.lolaspeak.networking.model.speak.aicontent

import com.google.gson.annotations.SerializedName

data class GeneratedAiContentResponse(
    @SerializedName("content_type")
    val contentType: String?,
    val content: GeneratedAiContent?,
    val available: Boolean,
    @SerializedName("exceeded_limit")
    val exceededLimit: Boolean,
    val limit: Int
)
