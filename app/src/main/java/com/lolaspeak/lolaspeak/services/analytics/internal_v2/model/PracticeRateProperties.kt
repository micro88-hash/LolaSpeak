package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class PracticeRateProperties(
    @SerializedName("journey_item_id")
    val journeyItemId: Integer,
    @SerializedName("journey_practice_type")
    val journeyPracticeType: String,
    val rate: Integer,
    val source: PracticeRateSource
)
