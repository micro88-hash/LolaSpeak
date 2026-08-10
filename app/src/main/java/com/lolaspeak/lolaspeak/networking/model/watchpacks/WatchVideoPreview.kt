package com.lolaspeak.lolaspeak.networking.model.watchpacks

import com.google.gson.annotations.SerializedName

data class WatchVideoPreview(
    val id: Int,
    val name: String,
    @SerializedName("cover_image")
    val coverImage: String?,
    val duration: Float,
    val status: String,
    val available: Boolean
)
