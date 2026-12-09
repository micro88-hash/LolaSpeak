package com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter

import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivityInput
import java.lang.ref.WeakReference

class WordsCollectionDataPresenter(
    private val activity: WeakReference<WordsCollectionDataActivityInput>
) : WordsCollectionDataPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentSaveButtonLoadingState(loading: Boolean) {
        activity.get()?.displaySaveButtonLoadingState(loading)
    }

    override fun presentSaveButtonEnabledState(enabled: Boolean) {
        activity.get()?.displaySaveButtonEnabledState(enabled)
    }

    override fun presentCollectionEmoji(emoji: String) {
        activity.get()?.displayCollectionEmoji(emoji)
    }

    override fun presentCollectionTitle(title: String) {
        activity.get()?.displayCollectionTitle(title)
    }

    override fun presentEmojiPicker() {
        activity.get()?.displayEmojiPicker()
    }

    override fun presentEditMode(editMode: Boolean) {
        activity.get()?.displayEditMode(editMode)
    }

    override fun presentActivityResult(packId: Int, packTitle: String, packEmoji: String) {
        activity.get()?.displayActivityResult(packId, packTitle, packEmoji)
    }
}
