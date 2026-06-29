package com.lolaspeak.lolaspeak.networking.model.words.main

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class WordsDataResponse(
    val achievements: List<WordsAchievement>,
    val categories: List<WordsCategory>,
    @SerializedName("user_fav_category")
    val favoritesPack: WordsFavoritesPack,
    @SerializedName("is_vocabulary_test_completed_v2")
    val isVocabularyTestCompleted: Boolean,
    val offsets: List<WordsOffset>,
    @SerializedName("practice_available")
    val practiceAvailable: Boolean,
    @SerializedName("seconds_next_practice")
    val secondsNextPractice: Long,
    @SerializedName("success_train_count")
    val successTrainCount: Int,
    @SerializedName("total_completed")
    val totalCompleted: Int,
    @SerializedName("total_in_progress")
    val totalInProgress: Int,
    @SerializedName("total_today_completed")
    val totalTodayCompleted: Int,
    @SerializedName("total_today_in_progress")
    val totalTodayInProgress: Int,
    @SerializedName("unspeakable_words_count")
    val unspeakableWordsCount: Int,
    @SerializedName("user_categories")
    val userPacks: List<WordsUserPack>,
    @SerializedName("words_fav_count")
    val wordsFavCount: Int
)
