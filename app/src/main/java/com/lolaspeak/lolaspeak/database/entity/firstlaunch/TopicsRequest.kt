package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import androidx.room.ColumnInfo

data class TopicsRequest(
    @ColumnInfo("favorite_topics")
    val favoriteTopics: List<Int>
)
