package com.lolaspeak.lolaspeak.modules.firstlaunch.model

import android.content.Context
import android.content.res.Resources
import com.google.android.gms.location.LocationRequest
import com.lolaspeak.lolaspeak.R
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class PracticeGoal(val i2: String, val i3: String, val i4: Int, val i5: Int) {
    MINUTES_30("MINUTES_30", 0, 30, R.drawable.minutes_30_per_day, R.drawable.first_launch_30_minutes_per_day, R.string.onboarding_goals_30minutes_description, 210, 288, 2160),
    MINUTES_15("MINUTES_15", 1, 15, R.drawable.minutes_15_per_day, R.drawable.first_launch_15_minutes_per_day, R.string.onboarding_goals_15minutes_description, LocationRequest.PRIORITY_NO_POWER, 144, 1080),
    MINUTES_5("MINUTES_5", 2, 5, R.drawable.minutes_5_per_day, R.drawable.first_launch_5_minutes_per_day, R.string.onboarding_goals_5minutes_description, 35, 48, 360)
    this.minutesPerDay = i2;
this.iconResource = i3;
this.graphResource = i4;
this.descriptionResource = i5;
this.wordsOneWeek = i6;
this.phrasesFourWeeks = i7;
this.minutesTwelveWeeks = i8;
}
