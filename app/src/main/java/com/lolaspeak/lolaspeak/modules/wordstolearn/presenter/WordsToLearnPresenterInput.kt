package com.lolaspeak.lolaspeak.modules.wordstolearn.presenter

import androidx.media3.common.MimeTypes
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem
import java.util.List
import java.util.Set
interface WordsToLearnPresenterInput {

    fun close(): Unit
    fun presentAlreadyLearnedWordsResult(): Unit
    fun presentButtonsEnabledState(enabled: Boolean): Unit
    fun presentIssueReportModal(wordId: Int): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentNoMoreWordsModal(): Unit
    fun presentSelectedWordsCount(selectedCount: Int): Unit
    fun presentSelectedWordsResult(words: Set<Integer>, launchedFromWidget: Boolean): Unit
    fun presentTotalWordsCount(totalCount: Int): Unit
    fun presentWordItem(index: Int): Unit
    fun presentWordSoundPlay(audio: String): Unit
    fun presentWordSoundStop(): Unit
    fun presentWordsToLearn(wordsToLearn: List<WordsToLearnItem>): Unit
    fun presentWordsToLearnTooltips(translationsEnabled: Boolean): Unit
}
