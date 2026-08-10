package com.lolaspeak.lolaspeak.database.entity.main

import com.lolaspeak.lolaspeak.database.entity.languages.UsersLanguage

data class HealthCheckResponse(
    val isLanguageSet: Boolean,
    val languages: List<UsersLanguage>,
    val onboardingFinished: Boolean,
    val subscriptionSource: String?
)
