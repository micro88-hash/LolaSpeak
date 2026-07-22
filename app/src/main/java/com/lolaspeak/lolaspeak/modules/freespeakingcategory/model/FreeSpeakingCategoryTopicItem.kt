package com.lolaspeak.lolaspeak.modules.freespeakingcategory.model

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatItem

data class FreeSpeakingCategoryTopicItem(
    val id: Int,
    val description: String,
    val image: String,
    val totalTopics: Int,
    val completedTopics: Int,
    val available: Boolean
) {
    constructor(model: FreeSpeakingTopicItem, available: Boolean) : this(
        model.id,
        model.description ?: "",
        model.smallImage ?: "",
        model.goalsCount,
        model.progress?.goalsPassed ?: 0,
        available
    )

    constructor(model: GeneratedAiChatItem, available: Boolean) : this(
        model.id,
        model.description,
        model.smallImage ?: "",
        model.goalsCount,
        model.progress?.goalsPassed ?: 0,
        available
    )
}
