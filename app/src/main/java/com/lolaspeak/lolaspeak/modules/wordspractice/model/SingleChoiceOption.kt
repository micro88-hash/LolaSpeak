package com.lolaspeak.lolaspeak.modules.wordspractice.model

data class SingleChoiceOption(
    val id: Int,
    val word: String,
    val state: State = State.NORMAL,
    val position: Int = 0,
) {
    enum class State {
        NORMAL,
        SELECTED,
        SELECTED_PLAYING,
        SELECTED_CORRECT_TEXT,
        SELECTED_CORRECT_WAVE,
        SELECTED_INCORRECT,
        CORRECT,
        DISABLED_TEXT,
        DISABLED_WAVE
    }
}
