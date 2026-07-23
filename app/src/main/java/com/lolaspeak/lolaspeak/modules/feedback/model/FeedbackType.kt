package com.lolaspeak.lolaspeak.modules.feedback.model

enum class FeedbackType {
    COURSE,
    EPISODES;

    override fun toString(): String {
        return when (this) {
            COURSE -> "COURSE"
            EPISODES -> "3_EPISODES"
        }
    }
}
