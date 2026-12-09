package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_data_response_info")
data class WordsDataResponseInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val totalCompleted: Int,
    val totalTodayCompleted: Int,
    val totalInProgress: Int,
    val totalTodayInProgress: Int,
    val unspeakableWordsCount: Int,
    val successTrainCount: Int,
    val secondsNextPractice: Long,
    val practiceAvailable: Boolean,
    val wordsFavCount: Int,
    val isVocabularyTestCompleted: Boolean
)