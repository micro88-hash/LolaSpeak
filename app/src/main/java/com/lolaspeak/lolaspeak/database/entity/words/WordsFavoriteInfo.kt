package com.lolaspeak.lolaspeak.database.entity.words

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Words the user added to favorites (local replacement for the server favorites pack). */
@Entity(tableName = "words_favorite_info")
data class WordsFavoriteInfo(
    @PrimaryKey
    val wordId: Int,
    val createdAt: Long = 0L,
)
