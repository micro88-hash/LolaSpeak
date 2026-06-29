package com.lolaspeak.lolaspeak.modules.firstlaunch.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class FirstLaunchPageItem(
    val itemsMatchParentWidth: Boolean,
    val multiselect: Boolean,
    val type: FirstLaunchPageType
)
