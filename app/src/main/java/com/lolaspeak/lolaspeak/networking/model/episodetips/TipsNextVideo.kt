package com.lolaspeak.lolaspeak.networking.model.episodetips

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class TipsNextVideo(
    val id: Int,
    val name: String,
    @SerializedName("pack_title")
    val packTitle: String,
    @SerializedName("cover_image")
    val coverImage: String?
) : Parcelable
