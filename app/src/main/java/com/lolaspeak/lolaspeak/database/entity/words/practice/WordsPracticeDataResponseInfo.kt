package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.room.Embedded
import androidx.room.Relation

data class WordsPracticeDataResponseInfo(
    @Embedded
    val wordsPracticeDataResponseInfo: WordsPracticeDataResponseInfoInfo,
    @Relation(
        entity = WordsPracticeItemInfo::class,
        parentColumn = "id",
        entityColumn = "wordsPracticeDataId"
    )
    val data: List<WordsPracticeItem>,
    @Relation(
        entity = WordsPracticeItemInfo::class,
        parentColumn = "id",
        entityColumn = "wordsPracticeDataId"
    )
    val repeatData: List<WordsPracticeItem>?,
)
