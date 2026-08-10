package com.lolaspeak.lolaspeak.database.entity.progress


data class Achievement(
    val amount: Int,
    val bigImage: String?,
    val id: Int,
    val image: String?,
    val shareImage: String?,
    val state: String,
    val totalAmount: Int
)
