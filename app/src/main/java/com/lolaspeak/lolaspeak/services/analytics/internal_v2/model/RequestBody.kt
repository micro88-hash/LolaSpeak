package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import androidx.core.app.NotificationCompat
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.facebook.devicerequests.internal.DeviceRequestsHelper
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents
import com.google.gson.annotations.SerializedName
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry
data class RequestBody(
    @SerializedName("application_info")
    val applicationInfo: ApplicationInfo,
    @SerializedName(DeviceRequestsHelper.DEVICE_INFO_PARAM)
    val deviceInfo: DeviceInfo,
    val event: String,
    val properties: Any,
    @SerializedName(SDKAnalyticsEvents.PARAMETER_SESSION_ID)
    val sessionId: String,
    @SerializedName("user_info")
    val userInfo: UserInfo
)
