package com.lolaspeak.lolaspeak.networking.model.streak

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.mixpanel.android.util.MPConstants
data class StreakData(
    val date: String,
    @SerializedName("is_freeze")
    val isFreeze: Boolean,
    val state: String
)
