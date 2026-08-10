package com.lolaspeak.lolaspeak.networking.model.speak.aicontent

import com.google.gson.annotations.SerializedName

data class AiContentGenerateResponse(
    val ok: Boolean,
    @SerializedName("exceeded_limit")
    val exceededLimit: Boolean,
    val limit: Int
)
