package com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter

import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem

interface PronunciationDetailsPresenterInput {
    fun close()
    fun presentScrollProgress(progress: Int)
    fun presentNextWord()
    fun presentWordByIndex(index: Int)
    fun presentTextToSpeech(word: String)
    fun presentTextToSpeechStop()
    fun presentPhraseText(phraseText: String)
    fun presentWords(words: MutableList<PronunciationDetailsItem>)
    fun presentPhraseTextSelectedWord(startIndex: Int, endIndex: Int)
    fun presentSymbols(symbols: List<TranscriptionElementItem>)
    fun presentSymbolSoundButtonPlay()
    fun presentSymbolSoundButtonStop()
    fun presentSymbolAudioPlay(audio: String)
    fun presentSymbolAudioStop()
    fun presentSymbolWatchButton(imageCover: String, videoCover: String)
    fun hideSymbolWatchButton()
    fun presentSymbolWatchVideo(watchVideoId: Int)
    fun presentLoaderState(visible: Boolean)
    fun presentWordsCollectionSelector()
    fun presentWordAddedNotification(word: String)
}
