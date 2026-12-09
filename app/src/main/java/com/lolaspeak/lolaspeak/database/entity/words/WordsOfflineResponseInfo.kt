package com.lolaspeak.lolaspeak.database.entity.words

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_offline_response_info")
data class WordsOfflineResponseInfo(
    @PrimaryKey
    val cacheKey: String,
    val payload: String
)
