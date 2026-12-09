package com.lolaspeak.lolaspeak.database.entity.speak

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategoryProgress
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategory as FreeSpeakingCategoryModel

data class FreeSpeakingCategory(
    val info: FreeSpeakingCategoryInfo,
    val items: List<FreeSpeakingItemWithProgress>
) {
    val progress get() = if (items.isEmpty()) null else FreeSpeakingCategoryProgress(
        total = items.size,
        completed = items.count { it.progress?.completed == true }
    )

    fun toModel() =
        FreeSpeakingCategoryModel(
            id = info.id,
            name = info.name,
            position = info.position,
            image = info.image,
            smallImage = info.smallImage,
            topics = items.map { it.toTopicModel()},
            progress = progress,
        )
}
