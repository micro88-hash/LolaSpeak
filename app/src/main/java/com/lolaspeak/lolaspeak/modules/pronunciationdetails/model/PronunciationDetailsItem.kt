package com.lolaspeak.lolaspeak.modules.pronunciationdetails.model

data class PronunciationDetailsItem(
    val word: String,
    val transcription: String,
    val transcriptionElements: List<TranscriptionElementItem>,
    var transcriptionStartIndex: Int = 0,
    var transcriptionEndIndex: Int = 0,
    var wordStartIndex: Int = 0,
    var wordEndIndex: Int = 0,
    var availableInFavorites: Boolean = true,
    var wordId: Int? = null
)
