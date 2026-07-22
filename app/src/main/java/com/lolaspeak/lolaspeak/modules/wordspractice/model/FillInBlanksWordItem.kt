package com.lolaspeak.lolaspeak.modules.wordspractice.model

data class FillInBlanksWordItem(
    val id: Int,
    val text: String,
    val isBlank: Boolean = false,
    val options: List<String> = emptyList(),
    val state: State = State.NORMAL,
) {
    enum class State {
        NORMAL,
        CORRECT,
        INCORRECT
    }
}
