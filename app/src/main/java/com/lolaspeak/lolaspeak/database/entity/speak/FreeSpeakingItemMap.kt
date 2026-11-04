package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "free_speaking_item_map",
    indices = [
        Index(value = ["sectionId", "sectionPos"]),
        Index(value = ["topicId", "topicPos"]),
    ]
)
data class FreeSpeakingItemMap(
    @PrimaryKey
    val itemId: Int,
    val sectionId: Int=-1,    // once completed, remove default value
    val sectionPos: Int=-1,    // once completed, remove default value
    val topicId: Int=-1,    // once completed, remove default value
    val topicPos: Int=-1,    // once completed, remove default value
)
