package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_favorites_pack_progress_info")
data class WordsFavoritesPackProgressInfo(
    @PrimaryKey
    val wordsPackId: Int,
    val total: Int,
    val completed: Int,
    val inProgress: Int
)
