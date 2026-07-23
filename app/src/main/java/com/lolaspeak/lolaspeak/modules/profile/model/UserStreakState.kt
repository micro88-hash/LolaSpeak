package com.lolaspeak.lolaspeak.modules.profile.model

enum class UserStreakState {
    ACTIVE,
    FUTURE,
    MISSED;

    companion object {
        fun parse(value: String): UserStreakState {
            return when (value) {
                "ACTIVE" -> ACTIVE
                "FUTURE" -> FUTURE
                "MISSED" -> MISSED
                else -> FUTURE
            }
        }
    }
}
