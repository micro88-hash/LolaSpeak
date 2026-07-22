package com.lolaspeak.lolaspeak.modules.freespeaking.model

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategory
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem

data class FreeSpeakingSelectedTopicItem(
    val id: Int,
    val image: String,
    val smallImage: String,
    val categoryImage: String,
    val categorySmallImage: String,
    val description: String,
    val categoryName: String,
    val goalsCount: Int,
    val goalsPassed: Int,
    val started: Boolean,
    val completed: Boolean,
    val available: Boolean
) {
    constructor(
        model: FreeSpeakingTopicItem,
        category: FreeSpeakingCategory?,
        freeSpeakingAvailable: Boolean
    ) : this(
        model.id,
        model.image ?: "",
        model.smallImage ?: "",
        category?.image ?: "",
        category?.smallImage ?: "",
        model.description ?: "",
        category?.name ?: "",
        model.goalsCount,
        model.progress?.goalsPassed ?: 0,
        model.progress != null,
        model.progress?.completed ?: false,
        freeSpeakingAvailable
    )
}
