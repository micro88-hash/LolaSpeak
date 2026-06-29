package com.lolaspeak.lolaspeak.networking.model.episodetips

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.google.gson.annotations.SerializedName
@Parcelize
data class TipsNextVideo(
    @SerializedName("cover_image")
    val coverImage: String,
    val id: Int,
    val name: String,
    @SerializedName("pack_title")
    val packTitle: String
) : Parcelable
