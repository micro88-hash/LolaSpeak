package com.lolaspeak.lolaspeak.networking.model.speak

import com.google.gson.annotations.SerializedName

data class FreeSpeakingCategory(
    val id: Int,
    val name: String,
    val position: Int,
    val image: String?,
    @SerializedName("small_image")
    val smallImage: String?,
    val topics: List<FreeSpeakingTopicItem>,
    val progress: FreeSpeakingCategoryProgress?
)
