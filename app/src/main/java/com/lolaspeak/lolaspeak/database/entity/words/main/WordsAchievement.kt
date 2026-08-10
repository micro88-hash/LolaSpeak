package com.lolaspeak.lolaspeak.database.entity.words.main


data class WordsAchievement(
    val id: Int,
    val image: String?,
    val shareImage: String?,
    val bigImage: String?,
    val state: String,
    val totalAmount: Int,
    val inProgressAmount: Int,
    val completedAmount: Int
)
