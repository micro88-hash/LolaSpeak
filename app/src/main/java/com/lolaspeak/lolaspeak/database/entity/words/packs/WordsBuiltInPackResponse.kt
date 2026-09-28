package com.lolaspeak.lolaspeak.database.entity.words.packs


data class WordsBuiltInPackResponse(
    val wordsBuiltInPackResponseInfo: WordsBuiltInPackResponseInfo,
    val data: List<WordsBuiltInPackItemInfo>,
)