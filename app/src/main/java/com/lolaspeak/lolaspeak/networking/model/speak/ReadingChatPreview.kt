package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class ReadingChatPreview(
    val available: Boolean,
    val cover: String,
    val id: Int,
    val preview: String,
    @SerializedName("preview_first_frame")
    val previewFirstFrame: String,
    val progress: List<ReadingChatPreviewProgress>,
    val title: String
)
