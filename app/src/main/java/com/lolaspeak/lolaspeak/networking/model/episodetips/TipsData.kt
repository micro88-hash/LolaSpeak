package com.lolaspeak.lolaspeak.networking.model.episodetips

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import com.mixpanel.android.util.MPConstants
import java.util.List
data class TipsData(
    val episodeName: String,
    @SerializedName("next_video")
    val nextVideo: TipsNextVideo,
    val tips: List<TipData>
)
