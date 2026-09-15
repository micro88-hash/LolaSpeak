package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Relation

@Entity(tableName = "words_practice_item")
data class WordsPracticeItem(
    @Embedded
    val wordsPracticeItem: WordsPracticeItemInfo,
    @Relation(
        entity = WordsPracticeItemDataInfoInfo::class,
        parentColumn = "id",
        entityColumn = "correctId"
    )
    val data: WordsPracticeItemDataInfo?
)
