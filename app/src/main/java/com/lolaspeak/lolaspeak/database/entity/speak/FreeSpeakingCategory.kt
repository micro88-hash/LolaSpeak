package com.lolaspeak.lolaspeak.database.entity.speak


data class FreeSpeakingCategory(
    val id: Int,
    val name: String,
    val position: Int,
    val image: String?,
    val smallImage: String?,
    val topics: List<FreeSpeakingTopicItem>,
    val progress: FreeSpeakingCategoryProgress?
)
