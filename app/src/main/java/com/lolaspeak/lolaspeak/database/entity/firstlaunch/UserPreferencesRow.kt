package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * The user's answers to the first-launch questionnaire (FirstLaunchActivity), table `user_preferences` (DB v18).
 * One row ([ID]); each POST /api/v1/users_preferences/... the questionnaire sends updates its column.
 * Null = not answered yet. Lists are JSON arrays of the item ids (`[1,5]`). Times are epoch milliseconds.
 *
 * The English level is also kept in app_state_info "english_level", which the rest of the app reads
 * (GET /api/v1/users_preferences/levels).
 */
@Entity(tableName = "user_preferences")
data class UserPreferencesRow(
    @PrimaryKey val id: Int = ID,
    /** "How did you find us?" item id (GET /api/v1/how_you_find_us -> how_you_find). */
    @ColumnInfo(name = "how_you_find_id") val howYouFindId: Int? = null,
    @ColumnInfo(name = "username") val username: String? = null,
    /** Age group item id (GET /api/v1/how_you_find_us -> age). */
    @ColumnInfo(name = "age_id") val ageId: Int? = null,
    /** BEGINNER / INTERMEDIATE / ADVANCED. */
    @ColumnInfo(name = "english_level") val englishLevel: String? = null,
    /** Where the user learned English (GET /api/v1/hows). */
    @ColumnInfo(name = "hows") val hows: String? = null,
    /** Why the user learns English (GET /api/v1/whys). */
    @ColumnInfo(name = "whys") val whys: String? = null,
    /** GET /api/v1/struggles. */
    @ColumnInfo(name = "struggles") val struggles: String? = null,
    /** Favorite topics (GET /api/v1/users_preferences/first_launch -> topics). */
    @ColumnInfo(name = "topics") val topics: String? = null,
    /** MINUTES_5 / MINUTES_15 / MINUTES_30. */
    @ColumnInfo(name = "practice_goal") val practiceGoal: String? = null,
    @ColumnInfo(name = "notifications_enabled") val notificationsEnabled: Boolean? = null,
    /** Daily reminder time as DailyNotificationTime.toString(). */
    @ColumnInfo(name = "notification_time") val notificationTime: String? = null,
    /** Set when the questionnaire reaches its last page (POST /api/v1/users_preferences/onboarding). */
    @ColumnInfo(name = "onboarding_finished_at") val onboardingFinishedAt: Long? = null,
    @ColumnInfo(name = "updated_at") val updatedAt: Long = 0,
) {
    companion object {
        const val ID = 1
    }
}
