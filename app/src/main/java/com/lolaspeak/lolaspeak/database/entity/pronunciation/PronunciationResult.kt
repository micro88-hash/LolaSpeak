package com.lolaspeak.lolaspeak.database.entity.pronunciation


data class PronunciationResult(
    val word: String,
    val probs: List<PronunciationProb>
)
