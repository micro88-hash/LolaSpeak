package com.lolaspeak.lolaspeak.modules.speak.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
data class SpeakListItem(
    val available: Boolean,
    val completed: Boolean,
    val completedCount: Int,
    val coverImage: String,
    val hasLoscar: Boolean,
    val id: Int,
    val level: String,
    val position: Int,
    val subtitle: String,
    val title: String,
    val titleImage: String,
    val totalCount: Int,
    val type: SpeakPracticeType
)
