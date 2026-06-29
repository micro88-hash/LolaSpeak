package com.lolaspeak.lolaspeak.modules.journey.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyFlowVersionResponse
data class JourneyFlowData(
    val currentFlow: JourneyFlowType,
    val useBothFlows: Boolean
)
