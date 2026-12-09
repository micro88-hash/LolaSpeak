package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.google.gson.annotations.SerializedName

data class Topic(
    val id: Int,
    val title: String,
    val icon: String?,
    @SerializedName("cover_image")
    val coverImage: String?
)
