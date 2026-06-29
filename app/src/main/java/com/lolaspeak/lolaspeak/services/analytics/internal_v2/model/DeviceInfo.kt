package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import io.sentry.protocol.Device
import java.util.List
data class DeviceInfo(
    val manufacturer: String,
    val model: String,
    @SerializedName("os_version")
    val osVersion: String
)
