package com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter

import androidx.media3.common.MimeTypes
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem
import java.util.List
interface PronunciationDetailsPresenterInput {

    fun close(): Unit
    fun hideSymbolWatchButton(): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentNextWord(): Unit
    fun presentPhraseText(phraseText: String): Unit
    fun presentPhraseTextSelectedWord(startIndex: Int, endIndex: Int): Unit
    fun presentScrollProgress(progress: Int): Unit
    fun presentSymbolAudioPlay(audio: String): Unit
    fun presentSymbolAudioStop(): Unit
    fun presentSymbolSoundButtonPlay(): Unit
    fun presentSymbolSoundButtonStop(): Unit
    fun presentSymbolWatchButton(imageCover: String, videoCover: String): Unit
    fun presentSymbolWatchVideo(watchVideoId: Int): Unit
    fun presentSymbols(symbols: List<TranscriptionElementItem>): Unit
    fun presentTextToSpeech(word: String): Unit
    fun presentTextToSpeechStop(): Unit
    fun presentWordAddedNotification(word: String): Unit
    fun presentWordByIndex(index: Int): Unit
    fun presentWords(words: List<PronunciationDetailsItem>): Unit
    fun presentWordsCollectionSelector(): Unit
}
