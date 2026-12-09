package com.lolaspeak.lolaspeak.modules.wordslist.model

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackItem
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackItem

data class WordListItem(
    val id: Int,
    val text: String,
    val trainTotal: Int,
    val mistakeTotal: Int,
    val completed: Boolean,
    val translation: String,
    val description: String,
    val voiceOver: String,
    val isAvailableForPractice: Boolean,
    val translationsEnabled: Boolean,
    val wordsCollectionKind: WordsCollectionKind,
    var isPlaying: Boolean = false,
    var showTopLine: Boolean = false
) {
    constructor(
        model: WordsProgressPackItem,
        translationsEnabled: Boolean,
        wordsCollectionKind: WordsCollectionKind
    ) : this(
        id = model.id,
        text = model.word,
        trainTotal = model.trainTotal,
        mistakeTotal = model.mistakeTotal,
        completed = model.completed,
        translation = model.translation,
        description = model.description?.joinToString("\n") ?: "",
        voiceOver = model.voiceOver ?: "",
        isAvailableForPractice = true,
        translationsEnabled = translationsEnabled,
        wordsCollectionKind = wordsCollectionKind
    )

    constructor(
        model: WordsBuiltInPackItem,
        translationsEnabled: Boolean,
        wordsCollectionKind: WordsCollectionKind
    ) : this(
        id = model.word.id,
        text = model.word.text,
        trainTotal = model.trainTotal,
        mistakeTotal = model.mistakeTotal,
        completed = model.completed,
        translation = model.word.translation,
        description = model.word.description?.joinToString("\n") ?: "",
        voiceOver = model.word.voiceOver ?: "",
        isAvailableForPractice = true,
        translationsEnabled = translationsEnabled,
        wordsCollectionKind = wordsCollectionKind
    )

    constructor(
        model: WordsUserPackItem,
        translationsEnabled: Boolean,
        wordsCollectionKind: WordsCollectionKind
    ) : this(
        id = model.word.id,
        text = model.word.text,
        trainTotal = model.trainTotal,
        mistakeTotal = model.mistakeTotal,
        completed = model.completed,
        translation = model.word.translation,
        description = model.word.description?.joinToString("\n") ?: "",
        voiceOver = model.word.voiceOver ?: "",
        isAvailableForPractice = true, //model.isAvailableForPractice,
        translationsEnabled = translationsEnabled,
        wordsCollectionKind = wordsCollectionKind
    )
}
