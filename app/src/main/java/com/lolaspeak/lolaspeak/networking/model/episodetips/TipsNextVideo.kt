package com.lolaspeak.lolaspeak.networking.model.episodetips

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.mixpanel.android.util.MPConstants
data class TipsNextVideo(
    @SerializedName("cover_image")
    val coverImage: String,
    val id: Int,
    val name: String,
    @SerializedName("pack_title")
    val packTitle: String
)
