package com.lolaspeak.lolaspeak.networking.model.words.practice

import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind


data class WordsPracticeItem(
    val id: Int,
    val name: String,   // added from api
    /**
     * kind of [WordsPracticeItemKind]:
     *    "TRANSLATE_SINGLE_CHOICE"
     *    "LISTEN_SINGLE_CHOICE"
     *    "FILL_IN_BLANKS"
     *    "TRANSLATE_PUZZLE"
     *    "LISTEN_PUZZLE"
     *    "TRANSLATE_PAIRS"
     *    "LISTEN_PAIRS"
     *    "READ_SPEAK"
     *    "TRANSLATE_SPEAK"
     * */
    val type: String,
    val data: WordsPracticeItemData?
)
