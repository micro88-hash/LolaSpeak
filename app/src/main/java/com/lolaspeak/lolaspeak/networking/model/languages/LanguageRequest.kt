package com.lolaspeak.lolaspeak.networking.model.languages

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class LanguageRequest(
    val language: Int,
    @SerializedName("set_onboarding_finished")
    val setOnboardingFinished: Boolean
)
