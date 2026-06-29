package com.lolaspeak.lolaspeak.modules.wordslist.presenter

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem
import java.util.List
interface WordsListPresenterInput {

    fun close(): Unit
    fun presentDailyWordsWidgetModal(): Unit
    fun presentDeleteCollectionAlert(packTitle: String): Unit
    fun presentFirstWordsFeedbackModal(packId: Int): Unit
    fun presentFiveStarRateModal(): Unit
    fun presentItemUpdate(items: List<WordListItem>): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentPaywall(): Unit
    fun presentPlay(text: String): Unit
    fun presentRenameCollection(packId: Int, packTitle: String, packEmoji: String): Unit
    fun presentSortModal(sortOptions: List<SortKindItem>): Unit
    fun presentStop(): Unit
    fun presentWinbackOffer(): Unit
    fun presentWordInReviewHint(): Unit
    fun presentWordItems(wordsCollectionKind: WordsCollectionKind, packTitle: String, packIcon: String, packEmoji: String, items: List<WordListItem>, practiceAvailable: Boolean, expiresInMillis: Long, hasWordsAvailableForPractice: Boolean): Unit
    fun presentWordsListReviewButtonTooltip(): Unit
    fun presentWordsPractice(wordsCollectionKind: WordsCollectionKind, selectedWords: List<Integer>, packId: Int, difficulty: String, wordsCount: Int): Unit
    fun presentWordsUserPackMenuModal(): Unit
}
