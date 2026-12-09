package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.Embedded
import androidx.room.Relation
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem as FreeSpeakingTopicItemModel
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramItem as FreeSpeakingProgramItemModel

data class FreeSpeakingItemWithProgress(
    @Embedded
    val item: FreeSpeakingItemInfo,
    @Relation(
        parentColumn = "id",
        entityColumn = "itemId"
    )
    val progress: FreeSpeakingItemProgress?
) {
    val locked get() = false

    fun toProgramModel(available: Boolean) = FreeSpeakingProgramItemModel(
        id = item.id,
        image = item.image,
        smallImage = item.smallImage,
        smallestImage = item.smallestImage,
        description = item.description,
        maxUsersPhraseCount = item.maxUsersPhraseCount,
        goalsCount = item.goalsCount,
        locked = locked,
        available = available,
        progress = progress?.toModel()
    )

    fun toTopicModel() = FreeSpeakingTopicItemModel(
        id = item.id,
        image = item.image,
        smallImage = item.smallImage,
        smallestImage = item.smallestImage,
        description = item.description,
        maxUsersPhraseCount = item.maxUsersPhraseCount,
        goalsCount = item.goalsCount,
        progress = progress?.toModel()
    )
}