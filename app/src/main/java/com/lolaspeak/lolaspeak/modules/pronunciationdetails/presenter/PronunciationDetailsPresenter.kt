package com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter

import com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem
import java.lang.ref.WeakReference

class PronunciationDetailsPresenter(
    private val activity: WeakReference<PronunciationDetailsActivityInput>
) : PronunciationDetailsPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentScrollProgress(progress: Int) {
        activity.get()?.displayScrollProgress(progress)
    }

    override fun presentNextWord() {
        activity.get()?.displayNextWord()
    }

    override fun presentWordByIndex(index: Int) {
        activity.get()?.displayWordByIndex(index)
    }

    override fun presentTextToSpeech(word: String) {
        activity.get()?.textToSpeech(word)
    }

    override fun presentTextToSpeechStop() {
        activity.get()?.stopTextToSpeech()
    }

    override fun presentPhraseText(phraseText: String) {
        activity.get()?.displayPhraseText(phraseText)
    }

    override fun presentWords(words: MutableList<PronunciationDetailsItem>) {
        activity.get()?.displayWords(words)
    }

    override fun presentPhraseTextSelectedWord(startIndex: Int, endIndex: Int) {
        activity.get()?.displayPhraseTextSelectedWord(startIndex, endIndex)
    }

    override fun presentSymbols(symbols: List<TranscriptionElementItem>) {
        activity.get()?.displaySymbols(symbols)
    }

    override fun presentSymbolSoundButtonPlay() {
        activity.get()?.displaySymbolSoundButtonPlay()
    }

    override fun presentSymbolSoundButtonStop() {
        activity.get()?.displaySymbolSoundButtonStop()
    }

    override fun presentSymbolAudioPlay(audio: String) {
        activity.get()?.displaySymbolAudioPlay(audio)
    }

    override fun presentSymbolAudioStop() {
        activity.get()?.displaySymbolAudioStop()
    }

    override fun presentSymbolWatchButton(imageCover: String, videoCover: String) {
        activity.get()?.displaySymbolWatchButton(imageCover, videoCover)
    }

    override fun hideSymbolWatchButton() {
        activity.get()?.hideSymbolWatchButton()
    }

    override fun presentSymbolWatchVideo(watchVideoId: Int) {
        activity.get()?.displaySymbolWatchVideo(watchVideoId)
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentWordsCollectionSelector() {
        activity.get()?.displayWordsCollectionSelector()
    }

    override fun presentWordAddedNotification(word: String) {
        activity.get()?.displayWordAddedNotification(word)
    }
}
