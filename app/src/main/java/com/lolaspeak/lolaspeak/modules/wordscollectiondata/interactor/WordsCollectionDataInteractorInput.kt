package com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor



interface WordsCollectionDataInteractorInput {

    fun collectionTitleChanged(title: String): Unit
    fun emojiSelected(emoji: String): Unit
    fun initialize(): Unit
    fun requestClose(): Unit
    fun requestEmojiPicker(): Unit
    fun requestWordsUserPackCreateOrUpdate(title: String, emoji: String): Unit
}
