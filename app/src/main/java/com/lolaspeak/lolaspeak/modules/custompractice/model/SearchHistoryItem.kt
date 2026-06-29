package com.lolaspeak.lolaspeak.modules.custompractice.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatItem
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContent
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentItem
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentItemProgress
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.collections.CollectionsKt
data class SearchHistoryItem(
    val available: Boolean,
    val completed: Int,
    val id: Int,
    val ids: List<Integer>,
    val image: String,
    val page: Int,
    val position: Int,
    val started: Boolean,
    val title: String,
    val total: Int,
    val type: AiContentType
)
