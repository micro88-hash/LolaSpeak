package com.lolaspeak.lolaspeak.modules.streakaward.model

enum class StreaksReachedGoalType {
    VIDEOS,
    ICONS,
    FREEZES;

    companion object {
        fun parse(value: String): StreaksReachedGoalType {
            return when (value) {
                "VIDEOS" -> VIDEOS
                "ICONS" -> ICONS
                "FREEZES" -> FREEZES
                else -> FREEZES
            }
        }
    }
}
