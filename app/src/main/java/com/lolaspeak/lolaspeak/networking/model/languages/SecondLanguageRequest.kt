package com.lolaspeak.lolaspeak.networking.model.languages

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class SecondLanguageRequest(
    @SerializedName("second_language")
    val secondLanguage: Int
)
