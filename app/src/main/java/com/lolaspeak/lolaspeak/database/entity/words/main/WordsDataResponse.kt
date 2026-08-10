package com.lolaspeak.lolaspeak.database.entity.words.main


data class WordsDataResponse(
    val achievements: List<WordsAchievement>,
    val categories: List<WordsCategory>,
    val favoritesPack: WordsFavoritesPack,
    val isVocabularyTestCompleted: Boolean,
    val offsets: List<WordsOffset>,
    val practiceAvailable: Boolean,
    val secondsNextPractice: Long,
    val successTrainCount: Int,
    val totalCompleted: Int,
    val totalInProgress: Int,
    val totalTodayCompleted: Int,
    val totalTodayInProgress: Int,
    val unspeakableWordsCount: Int,
    val userPacks: List<WordsUserPack>,
    val wordsFavCount: Int
)
