package com.lolaspeak.lolaspeak.services.remoteconfig.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class StudyBuddyConfig(
    val additionalTime: Long,
    val endTimePhrase: Long,
    val endTimeWord: Long,
    val phonemesPerSecond: Int,
    val similaritySensitivity: Float,
    val startTimePhrase: Long,
    val startTimeWord: Long
)
