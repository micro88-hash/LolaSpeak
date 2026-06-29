package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
data class FreeSpeakingCategoryProgress(
    val completed: Int,
    val total: Int
)
