package com.lolaspeak.lolaspeak.modules.words.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsFavoritesPack
import kotlin.random.Random
data class WordsPack(
    val cover: String,
    val emoji: String,
    val englishLevel: String,
    val id: Int,
    val isAvailable: Boolean,
    val title: String,
    val wordsCollectionKind: WordsCollectionKind,
    val wordsCompleted: Int,
    val wordsInProgress: Int,
    val wordsTotal: Int
)
