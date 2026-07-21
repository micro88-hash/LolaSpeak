package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.ColumnInfo

data class FreeSpeakingCategory(
    val id: Int,
    val image: String?,
    val name: String,
    val position: Int,
    val progress: FreeSpeakingCategoryProgress?,
    @ColumnInfo("small_image")
    val smallImage: String?,
    val topics: List<FreeSpeakingTopicItem>
)
