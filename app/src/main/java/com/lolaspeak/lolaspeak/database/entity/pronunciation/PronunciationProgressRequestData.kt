package com.lolaspeak.lolaspeak.database.entity.pronunciation

import androidx.room.ColumnInfo

data class PronunciationProgressRequestData(
    @ColumnInfo("audio_file")
    var audioFile: String = "",
    @ColumnInfo("phrase")
    var phraseID: Int = -1,
    @ColumnInfo("pronunciation_quality")
    var quality: Float = 0f,
    @ColumnInfo("fluency_quality")
    var fluencyQuality: Float = 0f,
    @ColumnInfo("intonation_quality")
    var intonationQuality: Float = 0f,
    @ColumnInfo("chars_per_second")
    var charsPerSecond: Float = 0f,
    @ColumnInfo("journey_unit")
    val journeyUnitId: Int? = null,
    var results: List<PronunciationResult>? = null,
    @ColumnInfo("phonemes_probabilities")
    var phonemesProbabilities: List<Float>? = null,
    @ColumnInfo("english_level")
    var englishLevel: String = "",
)
