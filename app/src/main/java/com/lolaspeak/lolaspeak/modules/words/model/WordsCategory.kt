package com.lolaspeak.lolaspeak.modules.words.model

import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCategory as NetworkWordsCategory

data class WordsCategory(
    val id: Int,
    val title: String,
    val packs: List<WordsPack>
) {
    constructor(model: NetworkWordsCategory, isSubscribed: Boolean) : this(
        id = model.id,
        title = model.title,
        packs = model.packs.map { WordsPack(it, isSubscribed, WordsCollectionKind.PACKS) }
    )
}
