package com.lolaspeak.lolaspeak.database.entity.pronunciation

import androidx.room.ColumnInfo

data class PronunciationProgress(
    @ColumnInfo("pronunciation_quality")
    val pronunciationQuality: Float,
    @ColumnInfo("audio_file")
    val audioFile: String?,
    val results: List<PronunciationResult>,
    @ColumnInfo("phonemes_probabilities")
    val phonemesProbabilities: List<Float>,
    @ColumnInfo("english_level")
    val englishLevel: String,
)
