package com.lolaspeak.lolaspeak.networking.model.gift

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class GiftPurchaseListResponse(
    val purchases: List<GiftPurchase>
)
