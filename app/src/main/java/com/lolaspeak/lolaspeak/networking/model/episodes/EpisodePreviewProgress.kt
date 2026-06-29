package com.lolaspeak.lolaspeak.networking.model.episodes

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.google.gson.annotations.SerializedName
@Parcelize
data class EpisodePreviewProgress(
    @SerializedName("oscar_quality")
    val oscarQuality: Float,
    @SerializedName("pronunciation_quality")
    val pronunciationQuality: Float,
    @SerializedName("tips_passed")
    val tipsPassed: Int,
    @SerializedName("training_quality")
    val trainingQuality: Float
) : Parcelable
