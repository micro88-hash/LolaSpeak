package com.lolaspeak.lolaspeak.modules.wordslist.activity

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem
import java.util.List
interface WordsListActivityInput {

    fun close(): Unit
    fun displayDailyWordsWidgetModal(): Unit
    fun displayDeleteCollectionAlert(packTitle: String): Unit
    fun displayFirstWordsFeedbackModal(packId: Int): Unit
    fun displayFiveStarRateModal(): Unit
    fun displayItemUpdate(items: List<WordListItem>): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayPaywall(): Unit
    fun displayPlay(text: String): Unit
    fun displayRenameCollection(packId: Int, packTitle: String, packEmoji: String): Unit
    fun displaySortModal(sortOptions: List<SortKindItem>): Unit
    fun displayStop(): Unit
    fun displayWinbackOffer(): Unit
    fun displayWordInReviewHint(): Unit
    fun displayWordItems(wordsCollectionKind: WordsCollectionKind, packTitle: String, packIcon: String, packEmoji: String, items: List<WordListItem>, practiceAvailable: Boolean, expiresInMillis: Long, hasWordsAvailableForPractice: Boolean): Unit
    fun displayWordsListReviewButtonTooltip(): Unit
    fun displayWordsPractice(wordsCollectionKind: WordsCollectionKind, selectedWords: List<Integer>, packId: Int, difficulty: String, wordsCount: Int): Unit
    fun displayWordsUserPackMenuModal(): Unit
}
