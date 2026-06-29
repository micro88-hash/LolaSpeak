package com.lolaspeak.lolaspeak.modules.wordstolearn.model

import androidx.media3.common.MimeTypes
import com.facebook.appevents.iap.InAppPurchaseConstants
import kotlin.random.Random
data class WordsToLearnItem(
    val audio: String,
    val id: Int,
    val translation: String,
    val word: String
)
