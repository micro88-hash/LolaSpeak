package com.lolaspeak.lolaspeak.modules.firstlaunch.model

import android.content.Context
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.lolaspeak.lolaspeak.R

enum class PracticeGoal(
    val minutesPerDay: Int,
    @DrawableRes val iconResource: Int,
    @DrawableRes val graphResource: Int,
    @StringRes val descriptionResource: Int,
    val wordsOneWeek: Int,
    val phrasesFourWeeks: Int,
    val minutesTwelveWeeks: Int
) {
    MINUTES_30(30, R.drawable.minutes_30_per_day, R.drawable.first_launch_30_minutes_per_day, R.string.onboarding_goals_30minutes_description, 210, 288, 2160),
    MINUTES_15(15, R.drawable.minutes_15_per_day, R.drawable.first_launch_15_minutes_per_day, R.string.onboarding_goals_15minutes_description, 105, 144, 1080),
    MINUTES_5(5, R.drawable.minutes_5_per_day, R.drawable.first_launch_5_minutes_per_day, R.string.onboarding_goals_5minutes_description, 35, 48, 360);

    fun getTitle(context: Context): String {
        val resources = context.resources
        return resources.getQuantityString(R.plurals.practice_goal_minutes, minutesPerDay, minutesPerDay)
    }
}
