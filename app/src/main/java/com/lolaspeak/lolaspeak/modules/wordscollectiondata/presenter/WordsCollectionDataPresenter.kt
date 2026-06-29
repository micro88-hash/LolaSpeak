package com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter

import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivityInput
import java.lang.ref.WeakReference
class WordsCollectionDataPresenter : WordsCollectionDataPresenterInput {
    private var xi: ,
    fun WordsCollectionDataPresenter(activity: WeakReference<WordsCollectionDataActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val wordsCollectionDataActivityInput: WordsCollectionDataActivityInput = activity.get()
        if (wordsCollectionDataActivityInput != null) {
        wordsCollectionDataActivityInput.close()
    }
    fun presentSaveButtonLoadingState(loading: Boolean): Unit {
        val wordsCollectionDataActivityInput: WordsCollectionDataActivityInput = activity.get()
        if (wordsCollectionDataActivityInput != null) {
        wordsCollectionDataActivityInput.displaySaveButtonLoadingState(loading)
    }
    fun presentSaveButtonEnabledState(enabled: Boolean): Unit {
        val wordsCollectionDataActivityInput: WordsCollectionDataActivityInput = activity.get()
        if (wordsCollectionDataActivityInput != null) {
        wordsCollectionDataActivityInput.displaySaveButtonEnabledState(enabled)
    }
    fun presentCollectionEmoji(emoji: String): Unit {
        val wordsCollectionDataActivityInput: WordsCollectionDataActivityInput = activity.get()
        if (wordsCollectionDataActivityInput != null) {
        wordsCollectionDataActivityInput.displayCollectionEmoji(emoji)
    }
    fun presentCollectionTitle(title: String): Unit {
        val wordsCollectionDataActivityInput: WordsCollectionDataActivityInput = activity.get()
        if (wordsCollectionDataActivityInput != null) {
        wordsCollectionDataActivityInput.displayCollectionTitle(title)
    }
    fun presentEmojiPicker(): Unit {
        val wordsCollectionDataActivityInput: WordsCollectionDataActivityInput = activity.get()
        if (wordsCollectionDataActivityInput != null) {
        wordsCollectionDataActivityInput.displayEmojiPicker()
    }
    fun presentEditMode(editMode: Boolean): Unit {
        val wordsCollectionDataActivityInput: WordsCollectionDataActivityInput = activity.get()
        if (wordsCollectionDataActivityInput != null) {
        wordsCollectionDataActivityInput.displayEditMode(editMode)
    }
    fun presentActivityResult(packId: Int, packTitle: String, packEmoji: String): Unit {
        val wordsCollectionDataActivityInput: WordsCollectionDataActivityInput = activity.get()
        if (wordsCollectionDataActivityInput != null) {
        wordsCollectionDataActivityInput.displayActivityResult(packId, packTitle, packEmoji)
    }
}
