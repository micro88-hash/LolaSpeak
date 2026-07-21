package com.lolaspeak.lolaspeak.database.entity.languages

import androidx.room.ColumnInfo

data class LanguageRequest(
    val language: Int,
    @ColumnInfo("set_onboarding_finished")
    val setOnboardingFinished: Boolean
)
