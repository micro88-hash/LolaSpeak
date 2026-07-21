package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.ColumnInfo

data class FreeSpeakingHintRequest(
    @ColumnInfo("topic_id")
    val topicId: Int,
    val message: String,
    val task: String
)
