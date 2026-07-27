package com.lolaspeak.lolaspeak.networking.model.pronunciation

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class TranscriptionElement(
    val audio: String,
    val example: String?,
    val symb: String,
    @SerializedName("watch_image_cover")
    val watchImageCover: String?,
    @SerializedName("watch_video_cover")
    val watchVideoCover: String?,
    @SerializedName("watch_video_id")
    val watchVideoId: Int
) : Parcelable
