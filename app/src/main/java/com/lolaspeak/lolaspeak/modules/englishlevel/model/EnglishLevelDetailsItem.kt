package com.lolaspeak.lolaspeak.modules.englishlevel.model

import androidx.annotation.StringRes

data class EnglishLevelDetailsItem(
    val animation: AnimationType,
    @StringRes val textResId: Int
) {
    enum class AnimationType(val source: String) {
        AI_CHATS("EnglishLevelAnimationAIChats.json"),
        CHATS("EnglishLevelAnimationChats.json"),
        EPISODES("EnglishLevelAnimationEpisodes.json"),
        PRONUNCIATION("EnglishLevelAnimationPronunciation.json"),
        WORDS("EnglishLevelAnimationWords.json")
    }
}
