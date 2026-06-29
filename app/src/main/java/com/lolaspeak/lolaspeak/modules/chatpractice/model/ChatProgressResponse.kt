package com.lolaspeak.lolaspeak.modules.chatpractice.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class ChatProgressResponse(
    val chatQuality: Float,
    val currentFreeSpeakingTaskCompleted: Boolean,
    val freeSpeakingAvailable: Boolean,
    val freeSpeakingCompleted: Boolean,
    val freeSpeakingCompletedTasks: Int,
    val freeSpeakingLevel: String,
    val freeSpeakingNativeness: Float,
    val freeSpeakingTask: FreeSpeakingTask,
    val freeSpeakingTotalTasks: Int,
    val freeSpeakingWordsSpoken: Int,
    val messages: List<ChatMessageItem>,
    val nextPhrase: NextPhraseItem
)
