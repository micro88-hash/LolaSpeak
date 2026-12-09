package com.lolaspeak.lolaspeak.modules.favoritesadd.model

import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponseItem

data class SentenceToWordsItem(
    val id: Int,
    val favorites: Boolean,
    val word: String,
    val lemmaBase: String,
    val lemmaType: String,
    val transcription: String,
    val translation: String,
    val voiceOver: String,
    val description: String,
    val positionInData: Int,
    var isAdded: Boolean = false
) {
    constructor(model: SentenceToWordsResponseItem, positionInData: Int) : this(
        id = model.lemma?.id ?: model.id,
        favorites = model.favorites,
        word = model.word,
        lemmaBase = model.lemma?.base ?: "",
        lemmaType = model.lemma?.type ?: "",
        transcription = model.transcription ?: "",
        translation = model.translation ?: "",
        voiceOver = model.voiceOver ?: "",
        description = model.description?.joinToString("\n") ?: "",
        positionInData = positionInData,
        isAdded = false
    )
}
