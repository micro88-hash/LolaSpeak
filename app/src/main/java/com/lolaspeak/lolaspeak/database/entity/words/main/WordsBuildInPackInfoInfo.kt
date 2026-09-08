package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_build_in_pack_info_info")
class WordsBuildInPackInfoInfo(
    @PrimaryKey
    val id: Int,
    val wordsBuildPackId: Int,
    val title: String,
    val cover: String?,
    val position: Int,
    val translation: String,
    val wordsCount: Int,
    val availableForFree: Boolean,
    val englishLevel: String? = ""
)