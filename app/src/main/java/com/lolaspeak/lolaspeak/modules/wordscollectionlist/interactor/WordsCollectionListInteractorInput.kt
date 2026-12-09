package com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor

import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem

interface WordsCollectionListInteractorInput {
    fun close()
    fun onCreate()
    fun onResume()
    fun requestWordsCollectionItem(item: WordsCollectionListItem)
}
