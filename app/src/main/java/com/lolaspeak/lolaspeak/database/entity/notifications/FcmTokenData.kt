package com.lolaspeak.lolaspeak.database.entity.notifications

data class FcmTokenData(
    val token: String,
    val device: String = "ANDROID",
)
