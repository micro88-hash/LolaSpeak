package com.lolaspeak.lolaspeak.modules.universalfeedback.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import io.sentry.clientreport.DiscardedEvent
data class UserComplaintReasonItem(
    val reason: UserComplaintReason
)
