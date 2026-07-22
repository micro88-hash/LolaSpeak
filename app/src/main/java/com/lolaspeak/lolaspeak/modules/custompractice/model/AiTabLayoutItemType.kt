package com.lolaspeak.lolaspeak.modules.custompractice.model

enum class AiTabLayoutItemType(
    val tabPosition: Int,
    val aiContentType: AiContentType
) {
    AI_CHAT(0, AiContentType.AI_CHAT),
    ACCENT(1, AiContentType.PHRASES),
    GRAMMAR(2, AiContentType.GRAMMAR_EXERCISE),
    WORDS(3, AiContentType.WORDS);

    companion object {
        fun fromAiContentType(value: AiContentType): AiTabLayoutItemType {
            return when (value) {
                AiContentType.GRAMMAR_SPEAKING,
                AiContentType.GRAMMAR_EXERCISE -> GRAMMAR
                AiContentType.PHRASES -> ACCENT
                AiContentType.WORDS -> WORDS
                else -> AI_CHAT
            }
        }

        fun getByPosition(position: Int): AiTabLayoutItemType {
            return entries.find { it.tabPosition == position } ?: AI_CHAT
        }
    }
}
