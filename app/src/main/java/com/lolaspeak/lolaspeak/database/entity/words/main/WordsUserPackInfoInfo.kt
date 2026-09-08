package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_user_pack_info_info")
class WordsUserPackInfoInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val packId: Int,
    val title: String,
    val emoji: String? = "",
)
