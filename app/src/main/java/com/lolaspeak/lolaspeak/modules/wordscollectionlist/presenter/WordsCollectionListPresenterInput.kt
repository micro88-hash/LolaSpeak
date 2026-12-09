package com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem

interface WordsCollectionListPresenterInput {
    fun close()
    fun presentLoaderState(visible: Boolean)
    fun presentWordsCollectionsList(items: List<WordsCollectionListItem>)
    fun presentWordsCollectionAdd()
    fun presentWordsList(
        wordsCollectionKind: WordsCollectionKind,
        packId: Int,
        packTitle: String,
        packCover: String,
        packEmoji: String,
        difficulty: String,
        wordsCount: Int
    )
    fun presentActivityResult(wordsCollectionKind: WordsCollectionKind, packId: Int)
}
