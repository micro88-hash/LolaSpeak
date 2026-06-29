package com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter



interface WordsCollectionDataPresenterInput {

    fun close(): Unit
    fun presentActivityResult(packId: Int, packTitle: String, packEmoji: String): Unit
    fun presentCollectionEmoji(emoji: String): Unit
    fun presentCollectionTitle(title: String): Unit
    fun presentEditMode(editMode: Boolean): Unit
    fun presentEmojiPicker(): Unit
    fun presentSaveButtonEnabledState(enabled: Boolean): Unit
    fun presentSaveButtonLoadingState(loading: Boolean): Unit
}
