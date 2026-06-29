package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.remoteconfig.RemoteConfigConstants
import com.google.gson.annotations.SerializedName
import io.sentry.protocol.App
data class ApplicationInfo(
    @SerializedName("app_build_number")
    val appBuildNumber: String,
    @SerializedName(App.JsonKeys.APP_VERSION)
    val appVersion: String
)
