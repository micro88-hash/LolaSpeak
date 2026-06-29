package com.lolaspeak.lolaspeak.modules.journey.model

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
data class NewJourneyItemFeedback(
    val currentGlobalPosition: Int,
    val episodeTips: Boolean,
    val itemId: Int,
    val rate: Int,
    val unitId: Int
)
