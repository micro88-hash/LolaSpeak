package com.lolaspeak.lolaspeak.modules.wordspractice.model

import androidx.annotation.StringRes
import com.lolaspeak.lolaspeak.R

enum class WordsPracticeItemKind(@StringRes val descriptionRes: Int) {
    TRANSLATE_SINGLE_CHOICE(R.string.screen_unspeakable_modes_translate_single_choice_title),
    LISTEN_SINGLE_CHOICE(R.string.screen_unspeakable_modes_listen_single_choice_title),
    FILL_IN_BLANKS(R.string.screen_unspeakable_modes_fill_in_blanks_title),
    TRANSLATE_PUZZLE(R.string.screen_unspeakable_modes_translate_puzzle_title),
    LISTEN_PUZZLE(R.string.screen_unspeakable_modes_listen_puzzle_title),
    TRANSLATE_PAIRS(R.string.screen_unspeakable_modes_translate_pairs_title),
    LISTEN_PAIRS(R.string.screen_unspeakable_modes_translate_pairs_title),
    READ_SPEAK(R.string.words_practice_header_read_and_speak),
    TRANSLATE_SPEAK(R.string.words_practice_header_translate_and_speak)
    ;

    companion object {
        fun parse(value: String): WordsPracticeItemKind? = when (value) {
            "TRANSLATE_SINGLE_CHOICE" -> TRANSLATE_SINGLE_CHOICE
            "LISTEN_SINGLE_CHOICE" -> LISTEN_SINGLE_CHOICE
            "FILL_IN_BLANKS" -> FILL_IN_BLANKS
            "TRANSLATE_PUZZLE" -> TRANSLATE_PUZZLE
            "LISTEN_PUZZLE" -> LISTEN_PUZZLE
            "TRANSLATE_PAIRS" -> TRANSLATE_PAIRS
            "LISTEN_PAIRS" -> LISTEN_PAIRS
            "READ_SPEAK" -> READ_SPEAK
            "TRANSLATE_SPEAK" -> TRANSLATE_SPEAK
            else -> null
        }
    }
}
