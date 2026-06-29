package com.lolaspeak.lolaspeak.modules.journeysettings.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
data class JourneySettingsItem(
    val disabled: Boolean,
    val itemType: JourneyItemType
)
