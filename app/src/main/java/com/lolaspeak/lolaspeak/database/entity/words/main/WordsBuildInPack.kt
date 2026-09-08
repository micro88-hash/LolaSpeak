package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.Embedded
import androidx.room.Relation

data class WordsBuildInPackInfo(
    @Embedded
    val wordsBuildInPackInfo: WordsBuildInPackInfoInfo,

    @Relation(
        entity = WordsPackProgressInfo::class,
        parentColumn = "id",
        entityColumn = "packId"
    )
    val progress: WordsPackProgressInfo? = null
)