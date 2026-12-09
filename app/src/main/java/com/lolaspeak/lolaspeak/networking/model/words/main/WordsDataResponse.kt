package com.lolaspeak.lolaspeak.networking.model.words.main

import com.google.gson.annotations.SerializedName

data class WordsDataResponse(
    @SerializedName("total_completed")
    val totalCompleted: Int,
    @SerializedName("total_today_completed")
    val totalTodayCompleted: Int,
    @SerializedName("total_in_progress")
    val totalInProgress: Int,
    @SerializedName("total_today_in_progress")
    val totalTodayInProgress: Int,
    @SerializedName("unspeakable_words_count")
    val unspeakableWordsCount: Int,
    @SerializedName("success_train_count")
    val successTrainCount: Int,
    @SerializedName("seconds_next_practice")
    val secondsNextPractice: Long,
    @SerializedName("practice_available")
    val practiceAvailable: Boolean,
    @SerializedName("words_fav_count")
    val wordsFavCount: Int,
    val offsets: List<WordsOffset>,
    val categories: List<WordsCategory>,
    val achievements: List<WordsAchievement>,
    @SerializedName("user_categories")
    val userPacks: List<WordsUserPack>,
    @SerializedName("user_fav_category")
    val favoritesPack: WordsFavoritesPack,
    @SerializedName("is_vocabulary_test_completed_v2")
    val isVocabularyTestCompleted: Boolean
)
