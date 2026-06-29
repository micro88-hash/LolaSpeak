package com.lolaspeak.lolaspeak.modules.wordstolearn.presenter

import androidx.media3.common.MimeTypes
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem
import java.lang.ref.WeakReference
import java.util.List
import java.util.Set
class WordsToLearnPresenter : WordsToLearnPresenterInput {
    private var xi: ,
    fun WordsToLearnPresenter(activity: WeakReference<WordsToLearnActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val wordsToLearnActivityInput: WordsToLearnActivityInput = activity.get()
        if (wordsToLearnActivityInput != null) {
        wordsToLearnActivityInput.close()
    }
    fun presentSelectedWordsResult(words: Set<Integer>, launchedFromWidget: Boolean): Unit {
        val wordsToLearnActivityInput: WordsToLearnActivityInput = activity.get()
        if (wordsToLearnActivityInput != null) {
        wordsToLearnActivityInput.displaySelectedWordsResult(words, launchedFromWidget)
    }
    fun presentAlreadyLearnedWordsResult(): Unit {
        val wordsToLearnActivityInput: WordsToLearnActivityInput = activity.get()
        if (wordsToLearnActivityInput != null) {
        wordsToLearnActivityInput.displayAlreadyLearnedWordsResult()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val wordsToLearnActivityInput: WordsToLearnActivityInput = activity.get()
        if (wordsToLearnActivityInput != null) {
        wordsToLearnActivityInput.displayLoaderState(visible)
    }
    fun presentSelectedWordsCount(selectedCount: Int): Unit {
        val wordsToLearnActivityInput: WordsToLearnActivityInput = activity.get()
        if (wordsToLearnActivityInput != null) {
        wordsToLearnActivityInput.displaySelectedWordsCount(selectedCount)
    }
    fun presentTotalWordsCount(totalCount: Int): Unit {
        val wordsToLearnActivityInput: WordsToLearnActivityInput = activity.get()
        if (wordsToLearnActivityInput != null) {
        wordsToLearnActivityInput.displayTotalWordsCount(totalCount)
    }
    fun presentWordsToLearn(wordsToLearn: List<WordsToLearnItem>): Unit {
        val wordsToLearnActivityInput: WordsToLearnActivityInput = activity.get()
        if (wordsToLearnActivityInput != null) {
        wordsToLearnActivityInput.displayWordsToLearn(wordsToLearn)
    }
    fun presentIssueReportModal(wordId: Int): Unit {
        val wordsToLearnActivityInput: WordsToLearnActivityInput = activity.get()
        if (wordsToLearnActivityInput != null) {
        wordsToLearnActivityInput.displayIssueReportModal(wordId)
    }
    fun presentWordItem(index: Int): Unit {
        val wordsToLearnActivityInput: WordsToLearnActivityInput = activity.get()
        if (wordsToLearnActivityInput != null) {
        wordsToLearnActivityInput.displayWordItem(index)
    }
    fun presentWordSoundPlay(audio: String): Unit {
        val wordsToLearnActivityInput: WordsToLearnActivityInput = activity.get()
        if (wordsToLearnActivityInput != null) {
        wordsToLearnActivityInput.displayWordSoundPlay(audio)
    }
    fun presentWordSoundStop(): Unit {
        val wordsToLearnActivityInput: WordsToLearnActivityInput = activity.get()
        if (wordsToLearnActivityInput != null) {
        wordsToLearnActivityInput.displayWordSoundStop()
    }
    fun presentNoMoreWordsModal(): Unit {
        val wordsToLearnActivityInput: WordsToLearnActivityInput = activity.get()
        if (wordsToLearnActivityInput != null) {
        wordsToLearnActivityInput.displayNoMoreWordsModal()
    }
    fun presentButtonsEnabledState(enabled: Boolean): Unit {
        val wordsToLearnActivityInput: WordsToLearnActivityInput = activity.get()
        if (wordsToLearnActivityInput != null) {
        wordsToLearnActivityInput.displayButtonsEnabledState(enabled)
    }
    fun presentWordsToLearnTooltips(translationsEnabled: Boolean): Unit {
        val wordsToLearnActivityInput: WordsToLearnActivityInput = activity.get()
        if (wordsToLearnActivityInput != null) {
        wordsToLearnActivityInput.displayWordsToLearnTooltips(translationsEnabled)
    }
}
