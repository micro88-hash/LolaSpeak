package com.lolaspeak.lolaspeak.networking.model.notifications

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys
data class FcmTokenData(
    val device: String,
    val token: String
)
