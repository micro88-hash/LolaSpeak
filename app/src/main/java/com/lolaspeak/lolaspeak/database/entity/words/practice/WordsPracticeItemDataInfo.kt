package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.room.Embedded
import androidx.room.Relation

data class WordsPracticeItemDataInfo(
    @Embedded
    val wordsPracticeItemData: WordsPracticeItemDataInfoInfo,
    @Relation(
        entity = WordsPracticeItemOptionInfo::class,
        parentColumn = "id",
        entityColumn = "correctId"
    )
    val options: List<WordsPracticeItemOptionInfo>,
)
