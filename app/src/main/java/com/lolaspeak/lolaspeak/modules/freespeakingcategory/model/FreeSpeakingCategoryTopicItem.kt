package com.lolaspeak.lolaspeak.modules.freespeakingcategory.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class FreeSpeakingCategoryTopicItem(
    val available: Boolean,
    val completedTopics: Int,
    val description: String,
    val id: Int,
    val image: String,
    val totalTopics: Int
)
