package com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter

import androidx.media3.common.MimeTypes
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem
import java.lang.ref.WeakReference
import java.util.List
class PronunciationDetailsPresenter : PronunciationDetailsPresenterInput {
    private var k: ,
    fun PronunciationDetailsPresenter(activity: WeakReference<PronunciationDetailsActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.close()
    }
    fun presentScrollProgress(progress: Int): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displayScrollProgress(progress)
    }
    fun presentNextWord(): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displayNextWord()
    }
    fun presentWordByIndex(index: Int): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displayWordByIndex(index)
    }
    fun presentTextToSpeech(word: String): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.textToSpeech(word)
    }
    fun presentTextToSpeechStop(): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.stopTextToSpeech()
    }
    fun presentPhraseText(phraseText: String): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displayPhraseText(phraseText)
    }
    fun presentWords(words: List<PronunciationDetailsItem>): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displayWords(words)
    }
    fun presentPhraseTextSelectedWord(startIndex: Int, endIndex: Int): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displayPhraseTextSelectedWord(startIndex, endIndex)
    }
    fun presentSymbols(symbols: List<TranscriptionElementItem>): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displaySymbols(symbols)
    }
    fun presentSymbolSoundButtonPlay(): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displaySymbolSoundButtonPlay()
    }
    fun presentSymbolSoundButtonStop(): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displaySymbolSoundButtonStop()
    }
    fun presentSymbolAudioPlay(audio: String): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displaySymbolAudioPlay(audio)
    }
    fun presentSymbolAudioStop(): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displaySymbolAudioStop()
    }
    fun presentSymbolWatchButton(imageCover: String, videoCover: String): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displaySymbolWatchButton(imageCover, videoCover)
    }
    fun hideSymbolWatchButton(): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.hideSymbolWatchButton()
    }
    fun presentSymbolWatchVideo(watchVideoId: Int): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displaySymbolWatchVideo(watchVideoId)
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displayLoaderState(visible)
    }
    fun presentWordsCollectionSelector(): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displayWordsCollectionSelector()
    }
    fun presentWordAddedNotification(word: String): Unit {
        val pronunciationDetailsActivityInput: PronunciationDetailsActivityInput = activity.get()
        if (pronunciationDetailsActivityInput != null) {
        pronunciationDetailsActivityInput.displayWordAddedNotification(word)
    }
}
