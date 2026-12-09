package com.lolaspeak.lolaspeak.database.entity.words.wordstolearn


data class SelectWordsRequest(
    val words: List<WordSelectionAnswer>,
    val prepareBatch: Boolean
)
