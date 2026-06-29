package com.lolaspeak.lolaspeak.modules.watch.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class WatchPackItemVideo(
    val coverImage: String,
    val coverShape: WatchPackItemCoverShape,
    val duration: String,
    val name: String,
    val packId: Int,
    val tipId: Int,
    val type: WatchPackItemType
)
