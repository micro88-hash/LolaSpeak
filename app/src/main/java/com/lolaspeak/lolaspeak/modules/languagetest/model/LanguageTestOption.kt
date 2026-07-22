package com.lolaspeak.lolaspeak.modules.languagetest.model

import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItemOption
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItemOption

data class LanguageTestOption(
    val id: String,
    val type: LanguageTestOptionType,
    val text: String,
    val image: String,
    val isCorrect: Boolean?,
    val correctPosition: Int?,
    val selected: Boolean,
) {
    constructor(
        item: GrammarTestItemOption,
        type: LanguageTestOptionType,
        selected: Boolean,
    ) : this(
        id = item.id,
        type = type,
        text = item.text,
        image = item.emoji ?: "",
        isCorrect = false,
        correctPosition = null,
        selected = selected,
    )

    constructor(
        item: LexicalTestItemOption,
        type: LanguageTestOptionType,
        selected: Boolean,
    ) : this(
        id = item.id.toString(),
        type = type,
        text = item.word ?: "",
        image = item.image ?: "",
        isCorrect = item.isCorrect,
        correctPosition = item.correctPosition,
        selected = selected,
    )
}
