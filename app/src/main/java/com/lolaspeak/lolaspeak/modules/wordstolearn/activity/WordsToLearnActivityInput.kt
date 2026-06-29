package com.lolaspeak.lolaspeak.modules.wordstolearn.activity

import androidx.media3.common.MimeTypes
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem
import java.util.List
import java.util.Set
interface WordsToLearnActivityInput {

    fun close(): Unit
    fun displayAlreadyLearnedWordsResult(): Unit
    fun displayButtonsEnabledState(enabled: Boolean): Unit
    fun displayIssueReportModal(wordId: Int): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayNoMoreWordsModal(): Unit
    fun displaySelectedWordsCount(selectedCount: Int): Unit
    fun displaySelectedWordsResult(words: Set<Integer>, launchedFromWidget: Boolean): Unit
    fun displayTotalWordsCount(totalCount: Int): Unit
    fun displayWordItem(index: Int): Unit
    fun displayWordSoundPlay(audio: String): Unit
    fun displayWordSoundStop(): Unit
    fun displayWordsToLearn(wordsToLearn: List<WordsToLearnItem>): Unit
    fun displayWordsToLearnTooltips(translationsEnabled: Boolean): Unit
}
