package com.lolaspeak.lolaspeak.networking.model.words.practice

import androidx.media3.common.MimeTypes
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class WordsPracticeItemData(
    val audio: String,
    @SerializedName("correct_id")
    val correctId: Int,
    val options: List<WordsPracticeItemOption>,
    val sentence: String,
    val task: String,
    val translation: String,
    val word: String
)
