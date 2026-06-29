package com.lolaspeak.lolaspeak.services.remoteconfig.model

import androidx.media3.exoplayer.ExoPlayer
import com.facebook.appevents.iap.InAppPurchaseConstants
data class PronunciationSettings(
    val beginnerSensitivity: Int,
    val endOfSpeechTimeout: Long,
    val phonemesPerSecond: Int,
    val sensitivity: Int
)
