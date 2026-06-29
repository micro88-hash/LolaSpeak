package com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivityInput
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem
import java.lang.ref.WeakReference
import java.util.List
class WordsCollectionListPresenter : WordsCollectionListPresenterInput {
    private var xi: ,
    fun WordsCollectionListPresenter(activity: WeakReference<WordsCollectionListActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val wordsCollectionListActivityInput: WordsCollectionListActivityInput = activity.get()
        if (wordsCollectionListActivityInput != null) {
        wordsCollectionListActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val wordsCollectionListActivityInput: WordsCollectionListActivityInput = activity.get()
        if (wordsCollectionListActivityInput != null) {
        wordsCollectionListActivityInput.displayLoaderState(visible)
    }
    fun presentWordsCollectionsList(items: List<WordsCollectionListItem>): Unit {
        val wordsCollectionListActivityInput: WordsCollectionListActivityInput = activity.get()
        if (wordsCollectionListActivityInput != null) {
        wordsCollectionListActivityInput.displayWordsCollectionsList(items)
    }
    fun presentWordsCollectionAdd(): Unit {
        val wordsCollectionListActivityInput: WordsCollectionListActivityInput = activity.get()
        if (wordsCollectionListActivityInput != null) {
        wordsCollectionListActivityInput.displayWordsCollectionAdd()
    }
    fun presentWordsList(wordsCollectionKind: WordsCollectionKind, packId: Int, packTitle: String, packCover: String, packEmoji: String, difficulty: String, wordsCount: Int): Unit {
        val wordsCollectionListActivityInput: WordsCollectionListActivityInput = activity.get()
        if (wordsCollectionListActivityInput != null) {
        wordsCollectionListActivityInput.displayWordsList(wordsCollectionKind, packId, packTitle, packCover, packEmoji, difficulty, wordsCount)
    }
    fun presentActivityResult(wordsCollectionKind: WordsCollectionKind, packId: Int): Unit {
        val wordsCollectionListActivityInput: WordsCollectionListActivityInput = activity.get()
        if (wordsCollectionListActivityInput != null) {
        wordsCollectionListActivityInput.displayActivityResult(wordsCollectionKind, packId)
    }
}
