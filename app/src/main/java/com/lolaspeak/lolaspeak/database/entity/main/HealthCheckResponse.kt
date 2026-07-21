package com.lolaspeak.lolaspeak.database.entity.main

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.languages.UsersLanguage

data class HealthCheckResponse(
    @ColumnInfo("is_language_set")
    val isLanguageSet: Boolean,
    val languages: List<UsersLanguage>,
    @ColumnInfo("onboarding_finished")
    val onboardingFinished: Boolean,
    @ColumnInfo("subscription_source")
    val subscriptionSource: String?
)
