package com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity

import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem

interface PronunciationDetailsActivityInput {

    fun close()
    fun displayScrollProgress(progress: Int)
    fun displayNextWord()
    fun displayWordByIndex(index: Int)
    fun textToSpeech(word: String)
    fun stopTextToSpeech()
    fun displayPhraseText(phraseText: String)
    fun displayWords(words: List<PronunciationDetailsItem>)
    fun displayPhraseTextSelectedWord(startIndex: Int, endIndex: Int)
    fun displaySymbols(symbols: List<TranscriptionElementItem>)
    fun displaySymbolSoundButtonPlay()
    fun displaySymbolSoundButtonStop()
    fun displaySymbolAudioPlay(audio: String)
    fun displaySymbolAudioStop()
    fun displaySymbolWatchButton(imageCover: String, videoCover: String)
    fun hideSymbolWatchButton()
    fun displaySymbolWatchVideo(watchVideoId: Int)
    fun displayLoaderState(visible: Boolean)
    fun displayWordsCollectionSelector()
    fun displayWordAddedNotification(word: String)
}
