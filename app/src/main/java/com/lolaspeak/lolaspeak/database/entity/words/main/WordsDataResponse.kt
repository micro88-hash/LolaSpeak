package com.lolaspeak.lolaspeak.database.entity.words.main


data class WordsDataResponse(
    val totalCompleted: Int,
    val totalTodayCompleted: Int,
    val totalInProgress: Int,
    val totalTodayInProgress: Int,
    val unspeakableWordsCount: Int,
    val successTrainCount: Int,
    val secondsNextPractice: Long,
    val practiceAvailable: Boolean,
    val wordsFavCount: Int,
    val offsets: List<WordsOffset>,
    val categories: List<WordsCategory>,
    val achievements: List<WordsAchievement>,
    val userPacks: List<WordsUserPack>,
    val favoritesPack: WordsFavoritesPack,
    val isVocabularyTestCompleted: Boolean
)
