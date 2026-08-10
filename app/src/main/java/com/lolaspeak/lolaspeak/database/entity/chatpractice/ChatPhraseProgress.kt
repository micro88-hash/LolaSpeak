package com.lolaspeak.lolaspeak.database.entity.chatpractice

import com.lolaspeak.lolaspeak.database.entity.pronunciation.PronunciationResult
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult

data class ChatPhraseProgress(
    val phraseId: Int,
    val recognizedText: String?,
    val quality: Float,
    val audioSource: String,
    val videoSource: String?,
    val preview: String?,
    val createdAt: String,
    val pronunciationResult: List<PronunciationResult>?,
    val phonemesProbabilities: List<Float>?,
    val guidedSpeakingCorrectedText: String?,
    val guidedSpeakingSimilarity: Float?,
    val guidedSpeakingInserts: List<GrammarResult.Insert>?,
    val guidedSpeakingDeletions: List<GrammarResult.Deletion>?,
    val guidedSpeakingReplaces: List<GrammarResult.Replace>?,
    val guidedSpeakingEquals: List<GrammarResult.Equal>?,
    val guidedSpeakingRecognizedSentenceList: List<String>?,
    val guidedSpeakingImprovedSentenceList: List<String>?,
)
