package com.lolaspeak.lolaspeak.modules.wordscollectionlist.router

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

interface WordsCollectionListRouterInput {
    fun close()
    fun openWordsCollectionAdd()
    fun openWordsList(
        wordsCollectionKind: WordsCollectionKind,
        packId: Int,
        packTitle: String,
        packCover: String,
        packEmoji: String,
        difficulty: String,
        wordsCount: Int
    )
}
