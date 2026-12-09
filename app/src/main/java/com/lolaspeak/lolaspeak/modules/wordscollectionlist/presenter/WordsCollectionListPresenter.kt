package com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivityInput
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem
import java.lang.ref.WeakReference

class WordsCollectionListPresenter(
    private val activity: WeakReference<WordsCollectionListActivityInput>
) : WordsCollectionListPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentWordsCollectionsList(items: List<WordsCollectionListItem>) {
        activity.get()?.displayWordsCollectionsList(items)
    }

    override fun presentWordsCollectionAdd() {
        activity.get()?.displayWordsCollectionAdd()
    }

    override fun presentWordsList(
        wordsCollectionKind: WordsCollectionKind,
        packId: Int,
        packTitle: String,
        packCover: String,
        packEmoji: String,
        difficulty: String,
        wordsCount: Int
    ) {
        activity.get()?.displayWordsList(
            wordsCollectionKind,
            packId,
            packTitle,
            packCover,
            packEmoji,
            difficulty,
            wordsCount
        )
    }

    override fun presentActivityResult(wordsCollectionKind: WordsCollectionKind, packId: Int) {
        activity.get()?.displayActivityResult(wordsCollectionKind, packId)
    }
}
