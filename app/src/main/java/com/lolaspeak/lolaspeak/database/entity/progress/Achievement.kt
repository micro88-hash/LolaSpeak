package com.lolaspeak.lolaspeak.database.entity.progress

import androidx.room.ColumnInfo

data class Achievement(
    val amount: Int,
    @ColumnInfo("big_image")
    val bigImage: String?,
    val id: Int,
    val image: String?,
    @ColumnInfo("share_image")
    val shareImage: String?,
    val state: String,
    @ColumnInfo("total_amount")
    val totalAmount: Int
)
