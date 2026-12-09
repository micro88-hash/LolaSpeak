package com.lolaspeak.lolaspeak.database.entity.favorites


data class SentenceToWordsResponseItem(
    val id: Int,
    val favorites: Boolean,
    val word: String,
    val lemma: Lemma?,
    val transcription: String?,
    val translation: String?,
    val voiceOver: String?,
    val description: List<String>?
) {
    data class Lemma(
        val base: String,
        val type: String?,
        val id: Int?,
    )
}
