package com.lolaspeak.lolaspeak.modules.wordslist.activity

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem

interface WordsListActivityInput {

    fun close()

    fun displayDailyWordsWidgetModal()

    fun displayDeleteCollectionAlert(packTitle: String)

    fun displayFirstWordsFeedbackModal(packId: Int)

    fun displayFiveStarRateModal()

    fun displayItemUpdate(items: List<WordListItem>)

    fun displayLoaderState(visible: Boolean)

    fun displayPaywall()

    fun displayPlay(text: String)

    fun displayRenameCollection(packId: Int, packTitle: String, packEmoji: String)

    fun displaySortModal(sortOptions: List<SortKindItem>)

    fun displayStop()

    fun displayWinbackOffer()

    fun displayWordInReviewHint()

    fun displayWordItems(
        wordsCollectionKind: WordsCollectionKind,
        packTitle: String,
        packIcon: String,
        packEmoji: String,
        items: List<WordListItem>,
        practiceAvailable: Boolean,
        expiresInMillis: Long,
        hasWordsAvailableForPractice: Boolean
    )

    fun displayWordsListReviewButtonTooltip()

    fun displayWordsPractice(
        wordsCollectionKind: WordsCollectionKind,
        selectedWords: List<Int>,
        packId: Int,
        difficulty: String,
        wordsCount: Int
    )

    fun displayWordsUserPackMenuModal()
}
