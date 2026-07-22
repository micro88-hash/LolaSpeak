package com.lolaspeak.lolaspeak.modules.freespeaking.model

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategory

data class FreeSpeakingCategoryItem(
    val id: Int,
    val name: String,
    val image: String,
    val totalTopics: Int,
    val completedTopics: Int,
    val isMyTopicsItem: Boolean
) {
    constructor(model: FreeSpeakingCategory) : this(
        model.id,
        model.name,
        model.image ?: "",
        model.progress?.total ?: 0,
        model.progress?.completed ?: 0,
        false
    )

    companion object {
        fun createMyTopicsItem(): FreeSpeakingCategoryItem {
            return FreeSpeakingCategoryItem(0, "", "", 0, 0, true)
        }
    }
}
