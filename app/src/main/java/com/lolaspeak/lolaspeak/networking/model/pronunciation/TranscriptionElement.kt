package com.lolaspeak.lolaspeak.networking.model.pronunciation

import android.os.Parcel
import android.os.Parcelable
import androidx.media3.common.MimeTypes
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.mixpanel.android.util.MPConstants
data class TranscriptionElement(
    val audio: String,
    val example: String,
    val symb: String,
    @SerializedName("watch_image_cover")
    val watchImageCover: String,
    @SerializedName("watch_video_cover")
    val watchVideoCover: String,
    @SerializedName("watch_video_id")
    val watchVideoId: Int
)
