package com.lolaspeak.lolaspeak.networking.model.episodeinfo

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class EpisodeInfoData(
    val id: Int,
    val name: String,
    @SerializedName("course_id")
    val courseId: Int,
    @SerializedName("course_title")
    val courseTitle: String,
    @SerializedName("tips_count")
    val tipsCount: Int,
    val progress: EpisodeInfoProgress?
) : Parcelable
