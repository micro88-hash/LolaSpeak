package com.lolaspeak.lolaspeak.modules.journey.model

import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.lolaspeak.lolaspeak.R

enum class JourneyItemType(
    @DrawableRes val icon32Res: Int,
    @DrawableRes val icon24Res: Int,
    @DrawableRes val backgroundRes: Int,
    @StringRes val titleTextRes: Int,
    @ColorRes val titleColorRes: Int
) {
    WORDS(R.drawable.ic_journey_new_words_32, R.drawable.ic_journey_new_words_24, R.drawable.journey_words_item_bg, R.string.content_kind_new_words, R.color.journey_color_words),
    WORDS_IN_PROGRESS(R.drawable.ic_journey_review_words_32, R.drawable.ic_journey_review_words_24, R.drawable.journey_words_item_bg, R.string.content_kind_review_words, R.color.journey_color_words),
    EPISODES(R.drawable.ic_journey_episode_32, R.drawable.ic_journey_episode_24, R.drawable.journey_episodes_item_bg, R.string.content_kind_episode, R.color.journey_color_episodes),
    TIPS(R.drawable.ic_journey_tips_32, R.drawable.ic_journey_tips_24, R.drawable.journey_episodes_item_bg, R.string.content_kind_tips, R.color.journey_color_episodes),
    PHRASES(R.drawable.ic_journey_pronunciation_32, R.drawable.ic_journey_pronunciation_24, R.drawable.journey_pronunciation_item_bg, R.string.content_kind_pronunciation, R.color.journey_color_pronunciation),
    WATCH_VIDEO(R.drawable.ic_journey_video_32, R.drawable.ic_journey_video_24, R.drawable.journey_watch_item_bg, R.string.content_kind_watch, R.color.journey_color_watch),
    CHATS(R.drawable.ic_journey_chats_32, R.drawable.ic_journey_chats_24, R.drawable.journey_chats_item_bg, R.string.content_kind_chat, R.color.journey_color_chats),
    GUIDED_SPEAKING(R.drawable.ic_journey_guided_speaking_32, R.drawable.ic_journey_guided_speaking_24, R.drawable.journey_chats_item_bg, R.string.content_kind_guided_speaking, R.color.journey_color_chats),
    FREE_SPEAKING(R.drawable.ic_journey_free_speaking_32, R.drawable.ic_journey_free_speaking_24, R.drawable.journey_chats_item_bg, R.string.content_kind_free_speaking, R.color.journey_color_chats),
    UNIT(0, 0, 0, 0, 0),
    UNIT_NEW(0, 0, 0, 0, 0);

    val analyticsValue: String
        get() = when (this) {
            WORDS -> "WORDS"
            WORDS_IN_PROGRESS -> "WORDS_IN_PROGRESS"
            EPISODES -> "EPISODE"
            TIPS -> "TIP"
            PHRASES -> "PHRASE"
            WATCH_VIDEO -> "WATCH_VIDEO"
            CHATS -> "CHAT"
            GUIDED_SPEAKING -> "GUIDED_SPEAKING"
            FREE_SPEAKING -> "FREE_SPEAKING"
            UNIT, UNIT_NEW -> ""
        }

    val settingsValue: String
        get() = when (this) {
            WORDS, WORDS_IN_PROGRESS -> SETTINGS_ITEM_TYPE_WORDS
            EPISODES -> SETTINGS_ITEM_TYPE_EPISODES
            TIPS -> SETTINGS_ITEM_TYPE_TIPS
            PHRASES -> SETTINGS_ITEM_TYPE_PHRASES
            WATCH_VIDEO -> SETTINGS_ITEM_TYPE_WATCH_VIDEO
            CHATS -> SETTINGS_ITEM_TYPE_CHATS
            GUIDED_SPEAKING -> SETTINGS_ITEM_TYPE_GUIDED_SPEAKING
            FREE_SPEAKING -> SETTINGS_ITEM_TYPE_FREE_SPEAKING
            UNIT, UNIT_NEW -> ""
        }

    companion object {
        private const val JOURNEY_ITEM_TYPE_WORDS = "WORDS"
        private const val JOURNEY_ITEM_TYPE_WORDS_IN_PROGRESS = "WORDS_IN_PROGRESS"
        private const val JOURNEY_ITEM_TYPE_EPISODES = "EPISODES"
        private const val JOURNEY_ITEM_TYPE_TIPS = "TIPS"
        private const val JOURNEY_ITEM_TYPE_PHRASES = "PHRASES"
        private const val JOURNEY_ITEM_TYPE_WATCH_VIDEO = "WATCH_VIDEO"
        private const val JOURNEY_ITEM_TYPE_CHATS = "CHATS"
        private const val JOURNEY_ITEM_TYPE_FREE_SPEAKING = "FREE_SPEAKING"
        
        private const val SETTINGS_ITEM_TYPE_WORDS = "WORDS"
        private const val SETTINGS_ITEM_TYPE_EPISODES = "EPISODE"
        private const val SETTINGS_ITEM_TYPE_TIPS = "TIP"
        private const val SETTINGS_ITEM_TYPE_PHRASES = "PHRASE_PACK"
        private const val SETTINGS_ITEM_TYPE_WATCH_VIDEO = "WATCH_VIDEO"
        private const val SETTINGS_ITEM_TYPE_CHATS = "CHAT"
        private const val SETTINGS_ITEM_TYPE_GUIDED_SPEAKING = "GUIDED_CHAT"
        private const val SETTINGS_ITEM_TYPE_FREE_SPEAKING = "FREE_SPEAKING"

        fun parseFromJourney(itemType: String, isGuidedSpeaking: Boolean, newJourney: Boolean): JourneyItemType =
            when (itemType) {
                JOURNEY_ITEM_TYPE_WORDS_IN_PROGRESS -> WORDS_IN_PROGRESS
                JOURNEY_ITEM_TYPE_WATCH_VIDEO -> WATCH_VIDEO
                JOURNEY_ITEM_TYPE_TIPS -> TIPS
                JOURNEY_ITEM_TYPE_CHATS -> if (isGuidedSpeaking) GUIDED_SPEAKING else CHATS
                JOURNEY_ITEM_TYPE_WORDS -> WORDS
                JOURNEY_ITEM_TYPE_PHRASES -> PHRASES
                JOURNEY_ITEM_TYPE_EPISODES -> EPISODES
                JOURNEY_ITEM_TYPE_FREE_SPEAKING -> FREE_SPEAKING
                else -> if (newJourney) UNIT_NEW else UNIT
            }

        fun parseFromSettings(itemType: String): JourneyItemType? = when (itemType) {
            SETTINGS_ITEM_TYPE_PHRASES -> PHRASES
            SETTINGS_ITEM_TYPE_EPISODES -> EPISODES
            SETTINGS_ITEM_TYPE_WATCH_VIDEO -> WATCH_VIDEO
            SETTINGS_ITEM_TYPE_TIPS -> TIPS
            SETTINGS_ITEM_TYPE_CHATS -> CHATS
            SETTINGS_ITEM_TYPE_GUIDED_SPEAKING -> GUIDED_SPEAKING
            SETTINGS_ITEM_TYPE_WORDS -> WORDS
            SETTINGS_ITEM_TYPE_FREE_SPEAKING -> FREE_SPEAKING
            else -> null
        }
    }
}
