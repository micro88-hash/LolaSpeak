package com.lolaspeak.lolaspeak.modules.journey.model

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import kotlin.NoWhenBranchMatchedException
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class JourneyItemType(val i2: String, val i3: String, val i4: Int, val i5: Int) {
    WORDS(JourneyWordsProgressRequest.TYPE_WORDS, 0, R.drawable.ic_journey_new_words_32, R.drawable.ic_journey_new_words_24, R.drawable.journey_words_item_bg, R.string.content_kind_new_words, R.color.journey_color_words),
    WORDS_IN_PROGRESS(JourneyWordsProgressRequest.TYPE_WORDS_IN_PROGRESS, 1, R.drawable.ic_journey_review_words_32, R.drawable.ic_journey_review_words_24, R.drawable.journey_words_item_bg, R.string.content_kind_review_words, R.color.journey_color_words),
    EPISODES(JOURNEY_ITEM_TYPE_EPISODES, 2, R.drawable.ic_journey_episode_32, R.drawable.ic_journey_episode_24, R.drawable.journey_episodes_item_bg, R.string.content_kind_episode, R.color.journey_color_episodes),
    TIPS(JOURNEY_ITEM_TYPE_TIPS, 3, R.drawable.ic_journey_tips_32, R.drawable.ic_journey_tips_24, R.drawable.journey_episodes_item_bg, R.string.content_kind_tips, R.color.journey_color_episodes),
    PHRASES(JOURNEY_ITEM_TYPE_PHRASES, 4, R.drawable.ic_journey_pronunciation_32, R.drawable.ic_journey_pronunciation_24, R.drawable.journey_pronunciation_item_bg, R.string.content_kind_pronunciation, R.color.journey_color_pronunciation),
    WATCH_VIDEO("WATCH_VIDEO", 5, R.drawable.ic_journey_video_32, R.drawable.ic_journey_video_24, R.drawable.journey_watch_item_bg, R.string.content_kind_watch, R.color.journey_color_watch),
    CHATS(JOURNEY_ITEM_TYPE_CHATS, 6, R.drawable.ic_journey_chats_32, R.drawable.ic_journey_chats_24, R.drawable.journey_chats_item_bg, R.string.content_kind_chat, R.color.journey_color_chats),
    GUIDED_SPEAKING(ANALYTICS_ITEM_TYPE_GUIDED_SPEAKING, 7, R.drawable.ic_journey_guided_speaking_32, R.drawable.ic_journey_guided_speaking_24, R.drawable.journey_chats_item_bg, R.string.content_kind_guided_speaking, R.color.journey_color_chats),
    FREE_SPEAKING("FREE_SPEAKING", 8, R.drawable.ic_journey_free_speaking_32, R.drawable.ic_journey_free_speaking_24, R.drawable.journey_chats_item_bg, R.string.content_kind_free_speaking, R.color.journey_color_chats),
    UNIT("UNIT", 9, 0, 0, 0, 0, 0),
    UNIT_NEW("UNIT_NEW", 10, 0, 0, 0, 0, 0)
    this.icon32Res = i2;
this.icon24Res = i3;
this.backgroundRes = i4;
this.titleTextRes = i5;
this.titleColorRes = i6;
}
