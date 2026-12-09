package com.lolaspeak.lolaspeak.modules.words.model

import com.lolaspeak.lolaspeak.networking.model.words.main.WordsBuildInPack
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsFavoritesPack
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPack
import kotlin.random.Random

data class WordsPack(
    val id: Int,
    val title: String,
    val cover: String,
    val emoji: String,
    val wordsTotal: Int,
    val wordsCompleted: Int,
    val wordsInProgress: Int,
    val isAvailable: Boolean,
    val englishLevel: String,
    val wordsCollectionKind: WordsCollectionKind
) {
    constructor(
        model: WordsBuildInPack,
        isSubscribed: Boolean,
        wordsCollectionKind: WordsCollectionKind
    ) : this(
        id = model.id,
        title = model.title,
        cover = model.cover ?: "",
        emoji = "",
        wordsTotal = model.progress.total,
        wordsCompleted = model.progress.completed,
        wordsInProgress = model.progress.inProgress,
        isAvailable = model.availableForFree || isSubscribed,
        englishLevel = if (model.englishLevel.isNullOrEmpty()) "A1" else model.englishLevel,
        wordsCollectionKind = wordsCollectionKind
    )

    constructor(model: WordsFavoritesPack) : this(
        id = Random.nextInt(Int.MIN_VALUE, 0),
        title = "",
        cover = "",
        emoji = "",
        wordsTotal = model.progress.total,
        wordsCompleted = model.progress.completed,
        wordsInProgress = model.progress.inProgress,
        isAvailable = true,
        englishLevel = "",
        wordsCollectionKind = WordsCollectionKind.FAVORITES
    )

    constructor(model: WordsUserPack) : this(
        id = model.id,
        title = model.title,
        cover = "",
        emoji = model.emoji ?: "",
        wordsTotal = model.progress?.total ?: 0,
        wordsCompleted = model.progress?.completed ?: 0,
        wordsInProgress = model.progress?.inProgress ?: 0,
        isAvailable = true,
        englishLevel = "",
        wordsCollectionKind = WordsCollectionKind.USER_PACKS
    )
}
