package com.lolaspeak.lolaspeak.database.entity.pronunciation


data class PronunciationProgress(
    val pronunciationQuality: Float,
    val audioFile: String?,
    val results: List<PronunciationResult>,
    val phonemesProbabilities: List<Float>,
    val englishLevel: String,
)
