package com.lolaspeak.lolaspeak.database.entity.journey

data class JourneyWordsProgressRequest(
    val type: String,
    val action: String,
    val words: List<Int>? = null,
) {
    companion object {
        const val TYPE_WORDS = "WORDS"
        const val TYPE_WORDS_IN_PROGRESS = "WORDS_IN_PROGRESS"
        const val ACTION_COMPLETED = "completed"
        const val ACTION_STARTED = "started"
    }
}
