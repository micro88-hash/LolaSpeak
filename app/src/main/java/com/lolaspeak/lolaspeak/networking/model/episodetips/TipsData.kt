package com.lolaspeak.lolaspeak.networking.model.episodetips

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
@Parcelize
data class TipsData(
    val episodeName: String,
    @SerializedName("next_video")
    val nextVideo: TipsNextVideo,
    val tips: List<TipData>
) : Parcelable
