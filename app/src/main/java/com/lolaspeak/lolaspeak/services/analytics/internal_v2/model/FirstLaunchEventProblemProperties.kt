package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model

import com.google.gson.annotations.SerializedName

data class FirstLaunchEventProblemProperties(
    val error: Boolean,
    @SerializedName("error_message")
    val errorMessage: String?,
    @SerializedName("event_version")
    val eventVersion: Int?,
    @SerializedName("total_cores")
    val totalCores: Int?,
    @SerializedName("screen_diag_inch")
    val screenDiagInch: Float?
)
