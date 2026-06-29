package com.lolaspeak.lolaspeak.modules.freespeaking.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class FreeSpeakingCategoryItem(
    val completedTopics: Int,
    val id: Int,
    val image: String,
    val isMyTopicsItem: Boolean,
    val name: String,
    val totalTopics: Int
)
