package com.lolaspeak.lolaspeak.networking.model.journey_v4

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class JourneySaveItemTypesRequest(
    @SerializedName("item_types")
    val itemTypes: List<String>
)
