package com.lolaspeak.lolaspeak.modules.feedback.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import io.sentry.protocol.DebugImage
data class FeedbackModel(
    val courseEmoji: String,
    val courseId: Integer,
    val courseText: String,
    val date: Long,
    val emoji: String,
    val episodeId: Integer,
    val text: String,
    val type: String,
    val uuid: String
)
