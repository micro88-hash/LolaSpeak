package com.lolaspeak.lolaspeak.services.linking.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.messaging.Constants
data class LinkingResponse(
    val label: String,
    val result: Boolean
)
