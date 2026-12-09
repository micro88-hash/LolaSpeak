package com.lolaspeak.lolaspeak.database.entity.speak

import com.lolaspeak.lolaspeak.database.entity.pronunciation.PronunciationPhrase
import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePack as PhrasePackModel

data class PhrasePack(
    val info: PhrasePackInfo,
    val categories: List<Int>,
    val data: List<PronunciationPhrase>,
) {
    fun toModel(available: Boolean): PhrasePackModel {
        val completed = data.count { it.progress != null }
        return PhrasePackModel(
            id = info.id,
            title = info.title,
            description = info.description,
            cover = info.cover,
            level = info.level,
            categories = categories,
            phrasesCount = data.size,
            completedPhrasesCount = completed,
            available = available,
            completed = data.size == completed
        )
    }
}
