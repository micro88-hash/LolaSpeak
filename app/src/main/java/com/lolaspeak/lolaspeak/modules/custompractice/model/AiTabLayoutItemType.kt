package com.lolaspeak.lolaspeak.modules.custompractice.model

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import java.util.Iterator
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class AiTabLayoutItemType {
    AI_CHAT("AI_CHAT", 0, 0, AiContentType.AI_CHAT),
    ACCENT("ACCENT", 1, 1, AiContentType.PHRASES),
    GRAMMAR("GRAMMAR", 2, 2, AiContentType.GRAMMAR_EXERCISE),
    WORDS(JourneyWordsProgressRequest.TYPE_WORDS, 3, 3, AiContentType.WORDS)

}
