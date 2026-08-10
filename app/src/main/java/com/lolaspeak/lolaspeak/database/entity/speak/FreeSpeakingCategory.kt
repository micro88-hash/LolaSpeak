package com.lolaspeak.lolaspeak.database.entity.speak


data class FreeSpeakingCategory(
    val id: Int,
    val image: String?,
    val name: String,
    val position: Int,
    val progress: FreeSpeakingCategoryProgress?,
    val smallImage: String?,
    val topics: List<FreeSpeakingTopicItem>
)
