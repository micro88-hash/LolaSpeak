package com.lolaspeak.lolaspeak.networking.model.episodes

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class EpisodePreviewProgress(
    @SerializedName("training_quality")
    val trainingQuality: Float?,
    @SerializedName("oscar_quality")
    val oscarQuality: Float?,
    @SerializedName("tips_passed")
    val tipsPassed: Int,
    @SerializedName("pronunciation_quality")
    val pronunciationQuality: Float?
) : Parcelable
