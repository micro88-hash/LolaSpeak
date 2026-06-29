package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import io.sentry.protocol.Device
data class UserInfo(
    val locale: String,
    @SerializedName("timezone_offset_seconds")
    val timezoneOffsetSeconds: Int
)
