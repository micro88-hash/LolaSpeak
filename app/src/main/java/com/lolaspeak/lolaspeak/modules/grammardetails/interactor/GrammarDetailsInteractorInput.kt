package com.lolaspeak.lolaspeak.modules.grammardetails.interactor

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

interface GrammarDetailsInteractorInput {

    fun initialize(): Unit
    fun requestToClose(): Unit
    fun requestWordsCollectionSelector(): Unit
    fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
}
