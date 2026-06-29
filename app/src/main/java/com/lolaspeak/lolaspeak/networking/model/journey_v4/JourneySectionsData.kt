package com.lolaspeak.lolaspeak.networking.model.journey_v4

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.journey.JourneySection
data class JourneySectionsData(
    @SerializedName("current_section")
    val currentSection: JourneySection,
    @SerializedName("disable_items_allowed")
    val itemTypesDisablingAllowed: Boolean,
    @SerializedName("next_section")
    val nextSection: JourneyNextSection
)
