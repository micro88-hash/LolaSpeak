package com.lolaspeak.lolaspeak.modules.chatpractice.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import java.util.List
data class RegularChatProgressRequestParams(
    val audioPath: String,
    val challengeId: Integer,
    val chatDifficulty: String,
    val grammarResult: GrammarResult,
    val intonationImagePath: String,
    val phonemesProbabilities: List<Float>,
    val phraseId: Int,
    val previewPath: String,
    val pronunciationResult: List<PronunciationResult>,
    val quality: Float,
    val recognizedString: String,
    val videoPath: String
)
