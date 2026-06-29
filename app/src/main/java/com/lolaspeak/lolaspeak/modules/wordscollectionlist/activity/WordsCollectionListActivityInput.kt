package com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem
import java.util.List
interface WordsCollectionListActivityInput {

    fun close(): Unit
    fun displayActivityResult(wordsCollectionKind: WordsCollectionKind, packId: Int): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayWordsCollectionAdd(): Unit
    fun displayWordsCollectionsList(items: List<WordsCollectionListItem>): Unit
    fun displayWordsList(wordsCollectionKind: WordsCollectionKind, packId: Int, packTitle: String, packCover: String, packEmoji: String, difficulty: String, wordsCount: Int): Unit
}
