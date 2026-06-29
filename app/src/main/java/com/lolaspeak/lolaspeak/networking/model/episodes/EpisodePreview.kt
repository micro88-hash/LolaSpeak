package com.lolaspeak.lolaspeak.networking.model.episodes

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.google.gson.annotations.SerializedName
@Parcelize
data class EpisodePreview(
    val available: Boolean,
    val cover: String,
    val duration: Float,
    val id: Int,
    val name: String,
    val progress: EpisodePreviewProgress,
    @SerializedName("tips_count")
    val tipsCount: Int
) : Parcelable
