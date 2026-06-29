package com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor

import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem
interface WordsCollectionListInteractorInput {

    fun close(): Unit
    fun onCreate(): Unit
    fun onResume(): Unit
    fun requestWordsCollectionItem(item: WordsCollectionListItem): Unit
}
