package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class FirstLaunchEventProblemProperties(
    val error: Boolean,
    @SerializedName("error_message")
    val errorMessage: String,
    @SerializedName("event_version")
    val eventVersion: Integer,
    @SerializedName("screen_diag_inch")
    val screenDiagInch: Float,
    @SerializedName("total_cores")
    val totalCores: Integer
)
