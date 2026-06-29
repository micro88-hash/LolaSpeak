package com.lolaspeak.lolaspeak.services.remoteconfig.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys
data class ReviewAccount(
    val email: String,
    val id: String,
    val token: String
)
