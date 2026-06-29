package com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity



interface WordsCollectionDataActivityInput {

    fun close(): Unit
    fun displayActivityResult(packId: Int, packTitle: String, packEmoji: String): Unit
    fun displayCollectionEmoji(emoji: String): Unit
    fun displayCollectionTitle(title: String): Unit
    fun displayEditMode(editMode: Boolean): Unit
    fun displayEmojiPicker(): Unit
    fun displaySaveButtonEnabledState(enabled: Boolean): Unit
    fun displaySaveButtonLoadingState(loading: Boolean): Unit
}
