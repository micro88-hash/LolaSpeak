package com.lolaspeak.lolaspeak.networking.model.practice

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class EpisodeProgressRequest(
    @SerializedName("episode")
    val episodeID: Int,
    @SerializedName("journey_unit")
    val journeyUnitId: Integer,
    @SerializedName("oscar_quality")
    val oscarQuality: Float,
    @SerializedName("segments_progress")
    val segmentProgressList: List<SegmentProgress>,
    @SerializedName("training_quality")
    val trainingQuality: Float
)
