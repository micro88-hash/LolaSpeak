package com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem

interface WordsCollectionListActivityInput {
    fun close()
    fun displayLoaderState(visible: Boolean)
    fun displayWordsCollectionsList(items: List<WordsCollectionListItem>)
    fun displayWordsCollectionAdd()
    fun displayWordsList(
        wordsCollectionKind: WordsCollectionKind,
        packId: Int,
        packTitle: String,
        packCover: String,
        packEmoji: String,
        difficulty: String,
        wordsCount: Int
    )
    fun displayActivityResult(wordsCollectionKind: WordsCollectionKind, packId: Int)
}
