package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.Embedded
import androidx.room.Relation


data class WordsCompletedPackResponseInfo(
    @Embedded
    val wordsCompletedPackResponseInfo: WordsCompletedPackResponseInfoInfo,
    @Relation(
        entity = WordsProgressPackItemInfo::class,
        parentColumn = "id",
        entityColumn = "progressPackId"
    )
    val completed: List<WordsProgressPackItemInfo>,
)
