package com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity

interface WordsCollectionDataActivityInput {

    fun close()
    fun displaySaveButtonLoadingState(loading: Boolean)
    fun displaySaveButtonEnabledState(enabled: Boolean)
    fun displayCollectionEmoji(emoji: String)
    fun displayCollectionTitle(title: String)
    fun displayEmojiPicker()
    fun displayEditMode(editMode: Boolean)
    fun displayActivityResult(packId: Int, packTitle: String, packEmoji: String)
}
