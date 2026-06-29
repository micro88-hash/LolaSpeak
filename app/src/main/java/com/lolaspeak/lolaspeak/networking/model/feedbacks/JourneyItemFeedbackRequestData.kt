package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.remoteconfig.RemoteConfigConstants
import com.google.gson.annotations.SerializedName
import io.sentry.protocol.App
data class JourneyItemFeedbackRequestData(
    @SerializedName("app_name")
    val appName: String,
    @SerializedName(App.JsonKeys.APP_VERSION)
    val appVersion: String,
    val platform: String,
    val rate: Int,
    val type: String,
    @SerializedName("unit_id")
    val unitId: Int
)
