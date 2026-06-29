package com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
interface PronunciationDetailsInteractorInput {

    fun addToFavorites(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit
    fun close(): Unit
    fun initialize(): Unit
    fun openSymbolWatchVideo(): Unit
    fun playCurrentWordSound(): Unit
    fun playSymbolAudio(): Unit
    fun requestNextWord(): Unit
    fun requestWordsCollectionSelector(): Unit
    fun setCurrentSymbolIndex(position: Int): Unit
    fun setCurrentWordByTextClick(index: Int): Unit
    fun setCurrentWordIndex(index: Int): Unit
    fun stopCurrentWordSound(): Unit
    fun stopSymbolAudio(): Unit
}
