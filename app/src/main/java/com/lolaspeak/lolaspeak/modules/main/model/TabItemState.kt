package com.lolaspeak.lolaspeak.modules.main.model

enum class TabItemState {
    JOURNEY,
    SPEAK,
    WORDS,
    GRAMMAR,
    WATCH;

    companion object {
        fun getByPosition(position: Int): TabItemState {
            return when (position) {
                0 -> JOURNEY
                1 -> SPEAK
                2 -> WORDS
                3 -> GRAMMAR
                4 -> WATCH
                else -> JOURNEY
            }
        }
    }
}
