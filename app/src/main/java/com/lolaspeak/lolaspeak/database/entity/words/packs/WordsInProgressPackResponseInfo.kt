package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.Embedded
import androidx.room.Relation


data class WordsInProgressPackResponseInfo(
    @Embedded
    val wordsInProgressPackResponseInfo: WordsInProgressPackResponseInfoInfo,
    @Relation(
        entity = WordsProgressPackItemInfo::class,
        entityColumn = "id",
        parentColumn = "progressPackId"
    )
    val inProgress: List<WordsProgressPackItemInfo>,

)
