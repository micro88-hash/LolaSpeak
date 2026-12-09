package com.lolaspeak.lolaspeak.modules.wordstolearn.activity

import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem

interface WordsToLearnActivityInput {
    fun close()
    fun displaySelectedWordsResult(words: Set<Int>, launchedFromWidget: Boolean)
    fun displayAlreadyLearnedWordsResult()
    fun displayLoaderState(visible: Boolean)
    fun displaySelectedWordsCount(selectedCount: Int)
    fun displayTotalWordsCount(totalCount: Int)
    fun displayWordsToLearn(wordsToLearn: List<WordsToLearnItem>)
    fun displayIssueReportModal(wordId: Int)
    fun displayWordItem(index: Int)
    fun displayWordSoundPlay(audio: String)
    fun displayWordSoundStop()
    fun displayNoMoreWordsModal()
    fun displayButtonsEnabledState(enabled: Boolean)
    fun displayWordsToLearnTooltips(translationsEnabled: Boolean)
}
