package com.lolaspeak.lolaspeak.database.entity.speak

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramSection as FreeSpeakingProgramSectionModel

data class FreeSpeakingProgramSection(
    val info: FreeSpeakingProgramSectionInfo,
    val items: List<FreeSpeakingItemWithProgress>
) {
    val currentIndex get() = items.indexOfFirst { it.progress == null || !it.progress.completed }

    fun toModel(available: Boolean) =
        FreeSpeakingProgramSectionModel(
            id = info.id,
            name = info.name,
            image = info.image,
            smallImage = info.smallImage,
            completed = items.all { it.progress?.completed == true },
            locked = false,
            available = available,
            items = items.mapIndexed { index, item ->
                item.toProgramModel(index <= currentIndex || item.progress != null)
            }
        )
}
