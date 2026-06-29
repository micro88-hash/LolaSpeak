package com.lolaspeak.lolaspeak.networking.model.episodeinfo

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress
@Parcelize
data class EpisodeInfoProgress(
    @SerializedName("oscar_quality")
    val oscarQuality: Float,
    @SerializedName("pronunciation_quality")
    val pronunciationQuality: Float,
    @SerializedName("segments_progress")
    val segmentsProgress: List<SegmentProgress>,
    @SerializedName("tips_passed")
    val tipsPassed: Integer,
    @SerializedName("training_quality")
    val trainingQuality: Float
) : Parcelable
