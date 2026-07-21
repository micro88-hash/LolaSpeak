package com.lolaspeak.lolaspeak.database.entity.words.wordstolearn


data class VocabularyTestDataResponse(
    val advanced: List<VocabularyTestWord>,
    val beginner: List<VocabularyTestWord>,
    val intermediate: List<VocabularyTestWord>
)
