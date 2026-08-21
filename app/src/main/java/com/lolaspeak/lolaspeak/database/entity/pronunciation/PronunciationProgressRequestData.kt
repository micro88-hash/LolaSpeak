package com.lolaspeak.lolaspeak.database.entity.pronunciation


data class PronunciationProgressRequestData(
    var audioFile: String = "",
    var phraseID: Int = -1,
    var quality: Float = 0f,
    var fluencyQuality: Float = 0f,
    var intonationQuality: Float = 0f,
    var charsPerSecond: Float = 0f,
    val journeyUnitId: Int? = null,
    var results: List<PronunciationResult>? = null,
    var phonemesProbabilities: List<Float>? = null,
    var englishLevel: String = "",
)
