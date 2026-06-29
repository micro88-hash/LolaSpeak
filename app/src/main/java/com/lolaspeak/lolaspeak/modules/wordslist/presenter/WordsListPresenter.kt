package com.lolaspeak.lolaspeak.modules.wordslist.presenter

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem
import java.lang.ref.WeakReference
import java.util.List
class WordsListPresenter : WordsListPresenterInput {
    private var k: ,
    fun WordsListPresenter(activity: WeakReference<WordsListActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayLoaderState(visible)
    }
    fun presentWordItems(wordsCollectionKind: WordsCollectionKind, packTitle: String, packIcon: String, packEmoji: String, items: List<WordListItem>, practiceAvailable: Boolean, expiresInMillis: Long, hasWordsAvailableForPractice: Boolean): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayWordItems(wordsCollectionKind, packTitle, packIcon, packEmoji, items, practiceAvailable, expiresInMillis, hasWordsAvailableForPractice)
    }
    fun presentItemUpdate(items: List<WordListItem>): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayItemUpdate(items)
    }
    fun presentPlay(text: String): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayPlay(text)
    }
    fun presentStop(): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayStop()
    }
    fun presentSortModal(sortOptions: List<SortKindItem>): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displaySortModal(sortOptions)
    }
    fun presentWordsPractice(wordsCollectionKind: WordsCollectionKind, selectedWords: List<Integer>, packId: Int, difficulty: String, wordsCount: Int): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayWordsPractice(wordsCollectionKind, selectedWords, packId, difficulty, wordsCount)
    }
    fun presentFiveStarRateModal(): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayFiveStarRateModal()
    }
    fun presentFirstWordsFeedbackModal(packId: Int): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayFirstWordsFeedbackModal(packId)
    }
    fun presentDailyWordsWidgetModal(): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayDailyWordsWidgetModal()
    }
    fun presentWordsListReviewButtonTooltip(): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayWordsListReviewButtonTooltip()
    }
    fun presentWordInReviewHint(): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayWordInReviewHint()
    }
    fun presentWordsUserPackMenuModal(): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayWordsUserPackMenuModal()
    }
    fun presentDeleteCollectionAlert(packTitle: String): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayDeleteCollectionAlert(packTitle)
    }
    fun presentRenameCollection(packId: Int, packTitle: String, packEmoji: String): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayRenameCollection(packId, packTitle, packEmoji)
    }
    fun presentPaywall(): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayPaywall()
    }
    fun presentWinbackOffer(): Unit {
        val wordsListActivityInput: WordsListActivityInput = activity.get()
        if (wordsListActivityInput != null) {
        wordsListActivityInput.displayWinbackOffer()
    }
}
