package com.lolaspeak.lolaspeak.modules.achievement.model

enum class AchievementState {
    COMPLETED,
    STARTED,
    LOCKED;

    companion object {
        fun parse(value: String): AchievementState {
            return when (value) {
                "COMPLETED" -> COMPLETED
                "STARTED" -> STARTED
                "LOCKED" -> LOCKED
                else -> LOCKED
            }
        }
    }
}
