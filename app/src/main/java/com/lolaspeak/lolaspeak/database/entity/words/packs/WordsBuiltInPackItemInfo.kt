package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "words_built_in_pack_item_info",
    indices = [Index(value = ["packId", "position"])]
)
data class WordsBuiltInPackItemInfo(
    @PrimaryKey
    val id: Int,
    val packId: Int,
    val wordId: Int,
    val position: Int,
    val mistakeTotal: Int,
    val trainTotal: Int,
    val completed: Boolean
)
