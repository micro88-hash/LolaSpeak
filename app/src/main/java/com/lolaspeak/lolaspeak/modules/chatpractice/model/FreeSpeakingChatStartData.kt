package com.lolaspeak.lolaspeak.modules.chatpractice.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import java.util.List
data class FreeSpeakingChatStartData(
    val chatId: Int,
    val completed: Boolean,
    val completedTasks: Int,
    val description: String,
    val isNew: Boolean,
    val localTTSVoiceType: ChatVoiceType,
    val maxUsersPhraseCount: Int,
    val messages: List<ChatMessageItem>,
    val nextPhrase: NextPhraseItem,
    val partnerName: String,
    val task: FreeSpeakingTask,
    val totalTasks: Int
)
