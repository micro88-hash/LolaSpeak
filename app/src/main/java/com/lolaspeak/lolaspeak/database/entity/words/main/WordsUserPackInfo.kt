package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.Embedded
import androidx.room.Relation

data class WordsUserPackInfo(
    @Embedded
    val wordsUserPackInfo: WordsUserPackInfoInfo,

    @Relation(
        entity = WordsPackProgressInfo::class,
        parentColumn = "packId",
        entityColumn = "packId"
    )
    val progress: WordsPackProgressInfo? = null
)