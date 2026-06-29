package com.lolaspeak.lolaspeak.modules.feedback.model

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class IssueReportSource {
    EPISODES("EPISODES", 0),
    TIPS("TIPS", 1),
    PHRASES("PHRASES", 2),
    WATCH_VIDEOS("WATCH_VIDEOS", 3),
    SETTINGS("SETTINGS", 4),
    CHATS("CHATS", 5),
    FREE_SPEAKING("FREE_SPEAKING", 6),
    FAQ("FAQ", 7),
    WORDS(JourneyWordsProgressRequest.TYPE_WORDS, 8),
    BUDDY("BUDDY", 9),
    GRAMMAR_SPEAKING("GRAMMAR_SPEAKING", 10),
    GRAMMAR_THEORY("GRAMMAR_THEORY", 11),
    GRAMMAR_EXERCISE("GRAMMAR_EXERCISE", 12)

}
