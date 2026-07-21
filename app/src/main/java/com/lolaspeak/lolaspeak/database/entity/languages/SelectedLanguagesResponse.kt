package com.lolaspeak.lolaspeak.database.entity.languages

import androidx.room.ColumnInfo

data class SelectedLanguagesResponse(
    val language: UsersLanguage?,
    @ColumnInfo("second_language")
    val secondLanguage: UsersLanguage?
)
