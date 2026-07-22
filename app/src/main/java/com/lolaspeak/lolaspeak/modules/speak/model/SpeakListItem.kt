package com.lolaspeak.lolaspeak.modules.speak.model

import com.lolaspeak.lolaspeak.networking.model.speak.Course
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem
import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePack
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakReadingChat

data class SpeakListItem(
    val id: Int,
    val title: String,
    val subtitle: String,
    val coverImage: String,
    val titleImage: String,
    val level: String,
    val available: Boolean,
    val completed: Boolean,
    val completedCount: Int,
    val totalCount: Int,
    val hasLoscar: Boolean,
    val type: SpeakPracticeType,
    val position: Int
) {
    constructor(model: FreeSpeakingTopicItem, available: Boolean, position: Int) : this(
        model.id,
        model.description ?: "",
        "",
        model.image ?: "",
        "",
        "",
        available,
        model.progress?.completed == true,
        0,
        0,
        false,
        SpeakPracticeType.FREE_SPEAKING,
        position
    )

    constructor(model: SpeakReadingChat) : this(
        model.id,
        model.partner.name,
        model.title,
        model.partner.cover ?: "",
        "",
        model.level,
        model.available,
        model.completed,
        0,
        0,
        false,
        SpeakPracticeType.READING_CHATS,
        0
    )

    constructor(model: Course) : this(
        model.id,
        "",
        "",
        model.coverImage ?: "",
        model.titleImage ?: "",
        "",
        model.available,
        model.completed,
        model.completedEpisodesCount,
        model.episodesCount,
        model.hasLoscar,
        SpeakPracticeType.EXPERIENCES,
        0
    )

    constructor(model: PhrasePack) : this(
        model.id,
        model.title,
        "",
        model.cover ?: "",
        "",
        model.level,
        model.available,
        model.completed,
        0,
        0,
        false,
        SpeakPracticeType.PRONUNCIATION,
        0
    )
}
