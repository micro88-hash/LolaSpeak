package com.lolaspeak.lolaspeak.database.entity.favorites

import androidx.room.ColumnInfo

data class SentenceToWordsResponseItem(
    val id: Int,
    val favorites: Boolean,
    val word: String,
    val lemma: Lemma?,
    val transcription: String?,
    val translation: String?,
    @ColumnInfo("voice_over")
    val voiceOver: String?,
    val description: List<String>?
) {
    data class Lemma(
        @ColumnInfo("ruby_base")
        val base: String,
        val type: String?,
        val id: Int?,
    )
}
