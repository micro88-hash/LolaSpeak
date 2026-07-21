package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.ColumnInfo

data class WordsAchievement(
    @ColumnInfo("big_image")
    val bigImage: String?,
    @ColumnInfo("completed_amount")
    val completedAmount: Int,
    val id: Int,
    val image: String?,
    @ColumnInfo("in_progress_amount")
    val inProgressAmount: Int,
    @ColumnInfo("share_image")
    val shareImage: String?,
    val state: String,
    @ColumnInfo("total_amount")
    val totalAmount: Int
)
