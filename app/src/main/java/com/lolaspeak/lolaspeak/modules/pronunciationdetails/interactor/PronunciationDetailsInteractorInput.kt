package com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind

interface PronunciationDetailsInteractorInput {

    fun initialize()
    fun setCurrentWordIndex(index: Int)
    fun setCurrentWordByTextClick(index: Int)
    fun requestNextWord()
    fun playCurrentWordSound()
    fun stopCurrentWordSound()
    fun setCurrentSymbolIndex(position: Int)
    fun close()
    fun playSymbolAudio()
    fun stopSymbolAudio()
    fun openSymbolWatchVideo()
    fun addToFavorites(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int)
    fun requestWordsCollectionSelector()
}
