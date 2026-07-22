package com.lolaspeak.lolaspeak.modules.wordslist.presenter

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem

interface WordsListPresenterInput {
    fun close()
    fun presentLoaderState(visible: Boolean)
    fun presentWordItems(
        wordsCollectionKind: WordsCollectionKind,
        packTitle: String,
        packIcon: String,
        packEmoji: String,
        items: List<WordListItem>,
        practiceAvailable: Boolean,
        expiresInMillis: Long,
        hasWordsAvailableForPractice: Boolean
    )
    fun presentItemUpdate(items: List<WordListItem>)
    fun presentPlay(text: String)
    fun presentStop()
    fun presentSortModal(sortOptions: List<SortKindItem>)
    fun presentWordsPractice(
        wordsCollectionKind: WordsCollectionKind,
        selectedWords: List<Int>,
        packId: Int,
        difficulty: String,
        wordsCount: Int
    )
    fun presentFiveStarRateModal()
    fun presentFirstWordsFeedbackModal(packId: Int)
    fun presentDailyWordsWidgetModal()
    fun presentWordsListReviewButtonTooltip()
    fun presentWordInReviewHint()
    fun presentWordsUserPackMenuModal()
    fun presentDeleteCollectionAlert(packTitle: String)
    fun presentRenameCollection(packId: Int, packTitle: String, packEmoji: String)
    fun presentPaywall()
    fun presentWinbackOffer()
}
