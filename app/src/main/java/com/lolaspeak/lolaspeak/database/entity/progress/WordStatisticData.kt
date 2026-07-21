package com.lolaspeak.lolaspeak.database.entity.progress

import androidx.room.ColumnInfo

data class WordStatisticData(
    @ColumnInfo("advanced_vocabulary")
    val advancedVocabulary: WordsStatisticItem,
    val idioms: WordsStatisticItem,
    @ColumnInfo("phrasal_verbs")
    val phrasalVerbs: WordsStatisticItem,
    val slang: WordsStatisticItem
)
