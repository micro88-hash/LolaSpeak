package com.lolaspeak.lolaspeak.database.entity.pronunciation

import androidx.room.ColumnInfo

data class PronunciationPhrasesData(
    val data: List<PronunciationPhrase>,
    @ColumnInfo("transcription_elements")
    val transcriptionElements: List<TranscriptionElement>
)
