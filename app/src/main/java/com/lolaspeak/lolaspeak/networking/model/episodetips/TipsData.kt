package com.lolaspeak.lolaspeak.networking.model.episodetips

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import kotlinx.parcelize.Parcelize

@Parcelize
data class TipsData(
    val episodeName: String? = null,
    val tips: List<TipData>,
    @SerializedName("next_video")
    val nextVideo: TipsNextVideo? = null
) : Parcelable
