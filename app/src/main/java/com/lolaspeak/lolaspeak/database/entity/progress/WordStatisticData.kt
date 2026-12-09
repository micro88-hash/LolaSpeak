package com.lolaspeak.lolaspeak.database.entity.progress


data class WordStatisticData(
    val advancedVocabulary: WordsStatisticItem,
    val idioms: WordsStatisticItem,
    val phrasalVerbs: WordsStatisticItem,
    val slang: WordsStatisticItem
)
