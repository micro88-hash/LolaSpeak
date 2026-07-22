package com.lolaspeak.lolaspeak.modules.wordslist.presenter

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem
import java.lang.ref.WeakReference

class WordsListPresenter(
    private val activity: WeakReference<WordsListActivityInput>
) : WordsListPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentWordItems(
        wordsCollectionKind: WordsCollectionKind,
        packTitle: String,
        packIcon: String,
        packEmoji: String,
        items: List<WordListItem>,
        practiceAvailable: Boolean,
        expiresInMillis: Long,
        hasWordsAvailableForPractice: Boolean
    ) {
        activity.get()?.displayWordItems(
            wordsCollectionKind,
            packTitle,
            packIcon,
            packEmoji,
            items,
            practiceAvailable,
            expiresInMillis,
            hasWordsAvailableForPractice
        )
    }

    override fun presentItemUpdate(items: List<WordListItem>) {
        activity.get()?.displayItemUpdate(items)
    }

    override fun presentPlay(text: String) {
        activity.get()?.displayPlay(text)
    }

    override fun presentStop() {
        activity.get()?.displayStop()
    }

    override fun presentSortModal(sortOptions: List<SortKindItem>) {
        activity.get()?.displaySortModal(sortOptions)
    }

    override fun presentWordsPractice(
        wordsCollectionKind: WordsCollectionKind,
        selectedWords: List<Int>,
        packId: Int,
        difficulty: String,
        wordsCount: Int
    ) {
        activity.get()?.displayWordsPractice(
            wordsCollectionKind,
            selectedWords,
            packId,
            difficulty,
            wordsCount
        )
    }

    override fun presentFiveStarRateModal() {
        activity.get()?.displayFiveStarRateModal()
    }

    override fun presentFirstWordsFeedbackModal(packId: Int) {
        activity.get()?.displayFirstWordsFeedbackModal(packId)
    }

    override fun presentDailyWordsWidgetModal() {
        activity.get()?.displayDailyWordsWidgetModal()
    }

    override fun presentWordsListReviewButtonTooltip() {
        activity.get()?.displayWordsListReviewButtonTooltip()
    }

    override fun presentWordInReviewHint() {
        activity.get()?.displayWordInReviewHint()
    }

    override fun presentWordsUserPackMenuModal() {
        activity.get()?.displayWordsUserPackMenuModal()
    }

    override fun presentDeleteCollectionAlert(packTitle: String) {
        activity.get()?.displayDeleteCollectionAlert(packTitle)
    }

    override fun presentRenameCollection(packId: Int, packTitle: String, packEmoji: String) {
        activity.get()?.displayRenameCollection(packId, packTitle, packEmoji)
    }

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun presentWinbackOffer() {
        activity.get()?.displayWinbackOffer()
    }
}
