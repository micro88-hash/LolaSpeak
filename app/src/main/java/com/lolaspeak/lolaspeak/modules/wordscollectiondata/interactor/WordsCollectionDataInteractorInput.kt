package com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor

interface WordsCollectionDataInteractorInput {

    fun initialize()
    fun requestClose()
    fun requestWordsUserPackCreateOrUpdate(title: String, emoji: String)
    fun collectionTitleChanged(title: String)
    fun emojiSelected(emoji: String)
    fun requestEmojiPicker()
}
