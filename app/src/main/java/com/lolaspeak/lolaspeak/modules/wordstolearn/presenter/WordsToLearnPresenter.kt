package com.lolaspeak.lolaspeak.modules.wordstolearn.presenter

import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem
import java.lang.ref.WeakReference

class WordsToLearnPresenter(
    private val activity: WeakReference<WordsToLearnActivityInput>
) : WordsToLearnPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentSelectedWordsResult(words: Set<Int>, launchedFromWidget: Boolean) {
        activity.get()?.displaySelectedWordsResult(words, launchedFromWidget)
    }

    override fun presentAlreadyLearnedWordsResult() {
        activity.get()?.displayAlreadyLearnedWordsResult()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentSelectedWordsCount(selectedCount: Int) {
        activity.get()?.displaySelectedWordsCount(selectedCount)
    }

    override fun presentTotalWordsCount(totalCount: Int) {
        activity.get()?.displayTotalWordsCount(totalCount)
    }

    override fun presentWordsToLearn(wordsToLearn: List<WordsToLearnItem>) {
        activity.get()?.displayWordsToLearn(wordsToLearn)
    }

    override fun presentIssueReportModal(wordId: Int) {
        activity.get()?.displayIssueReportModal(wordId)
    }

    override fun presentWordItem(index: Int) {
        activity.get()?.displayWordItem(index)
    }

    override fun presentWordSoundPlay(audio: String) {
        activity.get()?.displayWordSoundPlay(audio)
    }

    override fun presentWordSoundStop() {
        activity.get()?.displayWordSoundStop()
    }

    override fun presentNoMoreWordsModal() {
        activity.get()?.displayNoMoreWordsModal()
    }

    override fun presentButtonsEnabledState(enabled: Boolean) {
        activity.get()?.displayButtonsEnabledState(enabled)
    }

    override fun presentWordsToLearnTooltips(translationsEnabled: Boolean) {
        activity.get()?.displayWordsToLearnTooltips(translationsEnabled)
    }
}
