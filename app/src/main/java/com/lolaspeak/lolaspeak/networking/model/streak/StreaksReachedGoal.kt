package com.lolaspeak.lolaspeak.networking.model.streak

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
data class StreaksReachedGoal(
    val count: Int,
    val goal: Int,
    val id: Integer,
    val type: String
)
