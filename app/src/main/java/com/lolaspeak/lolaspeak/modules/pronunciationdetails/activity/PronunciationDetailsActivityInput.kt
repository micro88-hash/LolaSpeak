package com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity

import androidx.media3.common.MimeTypes
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem
import java.util.List
interface PronunciationDetailsActivityInput {

    fun close(): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayNextWord(): Unit
    fun displayPhraseText(phraseText: String): Unit
    fun displayPhraseTextSelectedWord(startIndex: Int, endIndex: Int): Unit
    fun displayScrollProgress(progress: Int): Unit
    fun displaySymbolAudioPlay(audio: String): Unit
    fun displaySymbolAudioStop(): Unit
    fun displaySymbolSoundButtonPlay(): Unit
    fun displaySymbolSoundButtonStop(): Unit
    fun displaySymbolWatchButton(imageCover: String, videoCover: String): Unit
    fun displaySymbolWatchVideo(watchVideoId: Int): Unit
    fun displaySymbols(symbols: List<TranscriptionElementItem>): Unit
    fun displayWordAddedNotification(word: String): Unit
    fun displayWordByIndex(index: Int): Unit
    fun displayWords(words: List<PronunciationDetailsItem>): Unit
    fun displayWordsCollectionSelector(): Unit
    fun hideSymbolWatchButton(): Unit
    fun stopTextToSpeech(): Unit
    fun textToSpeech(word: String): Unit
}
