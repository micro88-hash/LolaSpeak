package com.lolaspeak.lolaspeak.modules.firstlaunch.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.messaging.Constants
data class FirstLaunchListItem(
    val centerText: Boolean,
    val iconResource: Int,
    val iconUrl: String,
    val id: Int,
    val label: String,
    val labelResource: Int,
    val selected: Boolean,
    val showCheckBox: Boolean,
    val showIcon: Boolean,
    val value: String
)
