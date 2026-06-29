package com.lolaspeak.lolaspeak.networking.model.main

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.languages.UsersLanguage
import java.util.List
data class HealthCheckResponse(
    @SerializedName("is_language_set")
    val isLanguageSet: Boolean,
    val languages: List<UsersLanguage>,
    @SerializedName("onboarding_finished")
    val onboardingFinished: Boolean,
    @SerializedName("subscription_source")
    val subscriptionSource: String
)
