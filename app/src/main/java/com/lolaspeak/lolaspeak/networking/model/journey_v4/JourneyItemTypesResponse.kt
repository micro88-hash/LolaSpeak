package com.lolaspeak.lolaspeak.networking.model.journey_v4

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class JourneyItemTypesResponse(
    val data: List<JourneyItemTypeData>,
    @SerializedName("min_available_item_types")
    val minAvailableItemTypes: Int
)
