package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class FreeSpeakingData(
    val available: Boolean,
    val data: List<FreeSpeakingTopicItem>
)
