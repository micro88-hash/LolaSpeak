package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.Embedded
import androidx.room.Relation

data class WordsBuiltInPackItemWithWord(
    @Embedded
    val item: WordsBuiltInPackItemInfo,
    @Relation(
        parentColumn = "wordId",
        entityColumn = "id"
    )
    val word: WordItemData?
)
