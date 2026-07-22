package com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter

interface WordsCollectionDataPresenterInput {

    fun close()
    fun presentSaveButtonLoadingState(loading: Boolean)
    fun presentSaveButtonEnabledState(enabled: Boolean)
    fun presentCollectionEmoji(emoji: String)
    fun presentCollectionTitle(title: String)
    fun presentEmojiPicker()
    fun presentEditMode(editMode: Boolean)
    fun presentActivityResult(packId: Int, packTitle: String, packEmoji: String)
}
