package com.lolaspeak.lolaspeak.database.entity.words.wordstolearn


data class VocabularyTestDataResponse(
    val beginner: List<VocabularyTestWord>,
    val intermediate: List<VocabularyTestWord>,
    val advanced: List<VocabularyTestWord>
)
