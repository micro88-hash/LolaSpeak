package com.lolaspeak.lolaspeak.modules.achievement.model

enum class AchievementKind(val dbName: String) {
    LOSCAR_AWARDS("LOSCAR_AWARDS"),
    LORD_OF_TIME("LORD_OF_TIME"),
    PRONUNCIATION_GURU("PRONUNCIATION_GURU"),
    SPEAKING_MASTER("SPEAKING_MASTER"),
    STREAKS_POWER("STREAKS_POWER"),
    UNSPEAKABLE("UNSPEAKABLE");

    companion object {
        fun fromDbName(dbName: String): AchievementKind {
            return entries.find { it.dbName == dbName } ?: LOSCAR_AWARDS
        }
    }
}
