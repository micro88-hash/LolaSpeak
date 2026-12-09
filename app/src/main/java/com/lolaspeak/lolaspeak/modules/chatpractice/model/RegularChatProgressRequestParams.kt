package com.lolaspeak.lolaspeak.modules.chatpractice.model

import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult

data class RegularChatProgressRequestParams(
    val phraseId: Int,
    val chatDifficulty: String,
    val recognizedString: String,
    val quality: Float,
    val audioPath: String,
    val videoPath: String,
    val previewPath: String,
    val intonationImagePath: String,
    val pronunciationResult: List<PronunciationResult>?,
    val phonemesProbabilities: List<Float>?,
    val challengeId: Int?,
    val grammarResult: GrammarResult?
)
