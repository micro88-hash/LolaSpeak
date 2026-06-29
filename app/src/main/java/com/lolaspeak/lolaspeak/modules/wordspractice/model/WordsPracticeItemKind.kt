package com.lolaspeak.lolaspeak.modules.wordspractice.model

import com.lolaspeak.lolaspeak.R
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class WordsPracticeItemKind {
    TRANSLATE_SINGLE_CHOICE("TRANSLATE_SINGLE_CHOICE", 0, R.string.screen_unspeakable_modes_translate_single_choice_title),
    LISTEN_SINGLE_CHOICE("LISTEN_SINGLE_CHOICE", 1, R.string.screen_unspeakable_modes_listen_single_choice_title),
    FILL_IN_BLANKS("FILL_IN_BLANKS", 2, R.string.screen_unspeakable_modes_fill_in_blanks_title),
    TRANSLATE_PUZZLE("TRANSLATE_PUZZLE", 3, R.string.screen_unspeakable_modes_translate_puzzle_title),
    LISTEN_PUZZLE("LISTEN_PUZZLE", 4, R.string.screen_unspeakable_modes_listen_puzzle_title),
    TRANSLATE_PAIRS("TRANSLATE_PAIRS", 5, R.string.screen_unspeakable_modes_translate_pairs_title),
    LISTEN_PAIRS("LISTEN_PAIRS", 6, R.string.screen_unspeakable_modes_translate_pairs_title),
    READ_SPEAK("READ_SPEAK", 7, R.string.words_practice_header_read_and_speak),
    TRANSLATE_SPEAK("TRANSLATE_SPEAK", 8, R.string.words_practice_header_translate_and_speak)

}
