package com.lolaspeak.lolaspeak.modules.wordstolearn.presenter

import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem

interface WordsToLearnPresenterInput {
    fun close()
    fun presentSelectedWordsResult(words: Set<Int>, launchedFromWidget: Boolean)
    fun presentAlreadyLearnedWordsResult()
    fun presentLoaderState(visible: Boolean)
    fun presentSelectedWordsCount(selectedCount: Int)
    fun presentTotalWordsCount(totalCount: Int)
    fun presentWordsToLearn(wordsToLearn: List<WordsToLearnItem>)
    fun presentIssueReportModal(wordId: Int)
    fun presentWordItem(index: Int)
    fun presentWordSoundPlay(audio: String)
    fun presentWordSoundStop()
    fun presentNoMoreWordsModal()
    fun presentButtonsEnabledState(enabled: Boolean)
    fun presentWordsToLearnTooltips(translationsEnabled: Boolean)
}
