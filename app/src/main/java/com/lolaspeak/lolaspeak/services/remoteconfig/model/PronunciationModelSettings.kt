package com.lolaspeak.lolaspeak.services.remoteconfig.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class PronunciationModelSettings(
    val downloadUrl: String,
    val key: String,
    val version: Int
)
