package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.ColumnInfo

data class WordsDataResponse(
    val achievements: List<WordsAchievement>,
    val categories: List<WordsCategory>,
    @ColumnInfo("user_fav_category")
    val favoritesPack: WordsFavoritesPack,
    @ColumnInfo("is_vocabulary_test_completed_v2")
    val isVocabularyTestCompleted: Boolean,
    val offsets: List<WordsOffset>,
    @ColumnInfo("practice_available")
    val practiceAvailable: Boolean,
    @ColumnInfo("seconds_next_practice")
    val secondsNextPractice: Long,
    @ColumnInfo("success_train_count")
    val successTrainCount: Int,
    @ColumnInfo("total_completed")
    val totalCompleted: Int,
    @ColumnInfo("total_in_progress")
    val totalInProgress: Int,
    @ColumnInfo("total_today_completed")
    val totalTodayCompleted: Int,
    @ColumnInfo("total_today_in_progress")
    val totalTodayInProgress: Int,
    @ColumnInfo("unspeakable_words_count")
    val unspeakableWordsCount: Int,
    @ColumnInfo("user_categories")
    val userPacks: List<WordsUserPack>,
    @ColumnInfo("words_fav_count")
    val wordsFavCount: Int
)
