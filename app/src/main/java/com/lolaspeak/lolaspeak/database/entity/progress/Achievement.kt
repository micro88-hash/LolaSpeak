package com.lolaspeak.lolaspeak.database.entity.progress


data class Achievement(
    val id: Int,
    val amount: Int,
    val image: String?,
    val shareImage: String?,
    val bigImage: String?,
    val state: String,
    val totalAmount: Int
)
