package com.lolaspeak.lolaspeak.modules.chatpractice.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.random.Random
data class NextPhraseItem(
    val audioSource: String,
    val contentType: ChatPhraseContentType,
    val difficulty: ChatDifficulty,
    val id: Int,
    val imageSource: String,
    val linkingType: String,
    val maxMicrophoneDurationMillis: Int,
    val phraseId: Int,
    val showFavorites: Boolean,
    val targetSymbols: List<String>,
    val text: String,
    val transcription: String,
    val translation: String,
    val translationsEnabled: Boolean
)
