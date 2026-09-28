package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_pack_item_map")
data class WordsPackItemMap(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val wordId: Int,
    val packId: Int
)