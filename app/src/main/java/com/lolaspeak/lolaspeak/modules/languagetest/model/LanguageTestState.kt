package com.lolaspeak.lolaspeak.modules.languagetest.model

import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class LanguageTestState {
    VOCABULARY_TEST("VOCABULARY_TEST", 0),
    VOCABULARY_RESULT("VOCABULARY_RESULT", 1),
    GRAMMAR_INVITATION("GRAMMAR_INVITATION", 2),
    GRAMMAR_TEST("GRAMMAR_TEST", 3),
    GRAMMAR_RESULT("GRAMMAR_RESULT", 4),
    LEXICAL_INVITATION("LEXICAL_INVITATION", 5),
    LEXICAL_TEST("LEXICAL_TEST", 6),
    LEXICAL_RESULT("LEXICAL_RESULT", 7)

}
