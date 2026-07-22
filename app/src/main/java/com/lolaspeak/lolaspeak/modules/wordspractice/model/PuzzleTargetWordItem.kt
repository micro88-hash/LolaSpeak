package com.lolaspeak.lolaspeak.modules.wordspractice.model

data class PuzzleTargetWordItem(
    val id: Int,
    val text: String,
    val state: State = State.NORMAL,
) {
    enum class State {
        NORMAL,
        INCORRECT
    }
}
