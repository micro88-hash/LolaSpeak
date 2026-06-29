package com.lolaspeak.lolaspeak.networking.model.journey

import com.facebook.appevents.iap.InAppPurchaseConstants
import io.sentry.protocol.SentryThread
data class JourneyUpdates(
    val current: String,
    val modified: Boolean,
    val next: String
)
