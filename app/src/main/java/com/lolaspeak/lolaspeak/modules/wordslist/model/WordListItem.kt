package com.lolaspeak.lolaspeak.modules.wordslist.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
data class WordListItem(
    val completed: Boolean,
    val description: String,
    val id: Int,
    val isAvailableForPractice: Boolean,
    val mistakeTotal: Int,
    val text: String,
    val trainTotal: Int,
    val translation: String,
    val translationsEnabled: Boolean,
    val voiceOver: String,
    val wordsCollectionKind: WordsCollectionKind
)
