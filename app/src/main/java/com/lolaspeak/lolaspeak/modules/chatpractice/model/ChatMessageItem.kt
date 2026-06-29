package com.lolaspeak.lolaspeak.modules.chatpractice.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.random.Random
import kotlin.text.StringsKt
data class ChatMessageItem(
    val chatDifficulty: ChatDifficulty,
    val contentType: ChatPhraseContentType,
    val freeSpeakingPartnerImage: String,
    val id: Int,
    val isUserPhrase: Boolean,
    val partnerMessageTheme: PartnerMessageTheme,
    val phraseId: Int,
    val quality: Float,
    val showFavorites: Boolean
)
