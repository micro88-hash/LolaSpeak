package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.Embedded
import androidx.room.Relation

data class WordsCategory(
    @Embedded
    val wordsCategory: WordsCategoryInfo,

    @Relation(
        entity = WordsBuildInPackInfoInfo::class,
        parentColumn = "packId",
        entityColumn = "wordsCategoryInfoId"
    )
    val packs: List<WordsBuildInPackInfo> = emptyList()
)