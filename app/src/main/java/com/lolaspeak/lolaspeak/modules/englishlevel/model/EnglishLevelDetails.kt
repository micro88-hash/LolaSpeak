package com.lolaspeak.lolaspeak.modules.englishlevel.model

import android.content.Context
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel

class EnglishLevelDetails(
    private val fromLevel: EnglishLevel,
    private val toLevel: EnglishLevel
) {
    val items: List<EnglishLevelDetailsItem> = when {
        fromLevel == EnglishLevel.BEGINNER && toLevel == EnglishLevel.INTERMEDIATE -> listOf(
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.AI_CHATS,
                R.string.english_level_description_beginner_to_intermediate_ai_chats
            ),
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.PRONUNCIATION,
                R.string.english_level_description_beginner_to_intermediate_pronunciation
            ),
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.WORDS,
                R.string.english_level_description_beginner_to_intermediate_words
            ),
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.EPISODES,
                R.string.english_level_description_beginner_to_intermediate_episodes
            )
        )
        (fromLevel == EnglishLevel.BEGINNER || fromLevel == EnglishLevel.INTERMEDIATE) &&
            toLevel == EnglishLevel.ADVANCED -> listOf(
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.AI_CHATS,
                R.string.english_level_description_to_advanced_ai_chats
            ),
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.CHATS,
                R.string.english_level_description_to_advanced_guided_speaking
            ),
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.PRONUNCIATION,
                R.string.english_level_description_to_advanced_pronunciation
            ),
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.WORDS,
                R.string.english_level_description_to_advanced_words
            )
        )
        fromLevel == EnglishLevel.ADVANCED && toLevel == EnglishLevel.INTERMEDIATE -> listOf(
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.AI_CHATS,
                R.string.english_level_description_advanced_to_intermediate_ai_chats
            ),
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.CHATS,
                R.string.english_level_description_advanced_to_intermediate_guided_speaking
            ),
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.PRONUNCIATION,
                R.string.english_level_description_advanced_to_intermediate_pronunciation
            ),
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.WORDS,
                R.string.english_level_description_advanced_to_intermediate_words
            )
        )
        (fromLevel == EnglishLevel.INTERMEDIATE || fromLevel == EnglishLevel.ADVANCED) &&
            toLevel == EnglishLevel.BEGINNER -> listOf(
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.AI_CHATS,
                R.string.english_level_description_to_beginner_ai_chats
            ),
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.PRONUNCIATION,
                R.string.english_level_description_to_beginner_pronunciation
            ),
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.WORDS,
                R.string.english_level_description_to_beginner_words
            ),
            EnglishLevelDetailsItem(
                EnglishLevelDetailsItem.AnimationType.EPISODES,
                R.string.english_level_description_to_beginner_episodes
            )
        )
        else -> emptyList()
    }

    fun getTitle(context: Context): String {
        val fromTitle = context.resources.getString(fromLevel.titleResource)
        val arrow = if (context.resources.isRtl) " ← " else " → "
        val toTitle = context.resources.getString(toLevel.titleResource)
        return fromTitle + arrow + toTitle
    }
}
