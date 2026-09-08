package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_achievement_info")
data class WordsAchievementInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val packId: Int,
    val image: String? = "",
    val shareImage: String? = "",
    val bigImage: String? = "",
    val state: String,
    val totalAmount: Int,
    val inProgressAmount: Int,
    val completedAmount: Int
)
