package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.ColumnInfo

data class WordsCollectionsDataResponse(
    val categories: List<WordsCategory>,
    @ColumnInfo("user_categories")
    val userPacks: List<WordsUserPack>,
)
