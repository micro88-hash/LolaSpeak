package com.lolaspeak.lolaspeak.database.entity.words.wordstolearn


data class WordsToLearnDataResponse(
    val data: List<WordsToLearnItem>,
    val unspeakableWordsCount: Int
)
