package com.lolaspeak.lolaspeak.database.entity.words.wordstolearn


data class SelectWordsRequest(
    val prepareBatch: Boolean,
    val words: List<WordSelectionAnswer>
)
