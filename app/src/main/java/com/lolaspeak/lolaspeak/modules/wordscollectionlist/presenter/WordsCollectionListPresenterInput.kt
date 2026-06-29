package com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem
import java.util.List
interface WordsCollectionListPresenterInput {

    fun close(): Unit
    fun presentActivityResult(wordsCollectionKind: WordsCollectionKind, packId: Int): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentWordsCollectionAdd(): Unit
    fun presentWordsCollectionsList(items: List<WordsCollectionListItem>): Unit
    fun presentWordsList(wordsCollectionKind: WordsCollectionKind, packId: Int, packTitle: String, packCover: String, packEmoji: String, difficulty: String, wordsCount: Int): Unit
}
