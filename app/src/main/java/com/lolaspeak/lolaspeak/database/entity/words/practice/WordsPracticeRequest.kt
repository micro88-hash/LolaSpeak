package com.lolaspeak.lolaspeak.database.entity.words.practice

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

data class WordsPracticeRequest(
    val wordsType: WordsCollectionKind? = null,
    val packId: Int? = null,
    val words: List<Int>? = null,
)
