package com.lolaspeak.lolaspeak.database.entity.faq


data class FaqItem(
    val id: Int,
    val name: String,
    val description: String,
    val keywords: String,
    val position: Int
)
