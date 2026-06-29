package com.lolaspeak.lolaspeak.networking.model.gift

import androidx.core.app.NotificationCompat
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class GiftPromoListResponse(
    @SerializedName(NotificationCompat.CATEGORY_PROMO)
    val giftPromoList: List<GiftPromo>
)
