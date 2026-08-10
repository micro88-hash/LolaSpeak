package com.lolaspeak.lolaspeak.database.entity.words.main


data class WordsAchievement(
    val bigImage: String?,
    val completedAmount: Int,
    val id: Int,
    val image: String?,
    val inProgressAmount: Int,
    val shareImage: String?,
    val state: String,
    val totalAmount: Int
)
