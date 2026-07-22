package com.lolaspeak.lolaspeak.modules.phrasepacklist.model

import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePack

data class PhrasePackListItem(
    val id: Int,
    val title: String,
    val cover: String,
    val categories: List<Int>,
    val level: String,
    val phrasesCount: Int,
    val completedPhrasesCount: Int,
    val available: Boolean,
    val completed: Boolean,
    val position: Int
) {
    constructor(pack: PhrasePack, position: Int) : this(
        pack.id,
        pack.title,
        pack.cover ?: "",
        pack.categories,
        pack.level,
        pack.phrasesCount,
        pack.completedPhrasesCount,
        pack.available,
        pack.completed,
        position
    )
}
