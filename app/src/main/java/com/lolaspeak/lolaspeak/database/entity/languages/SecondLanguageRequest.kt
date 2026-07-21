package com.lolaspeak.lolaspeak.database.entity.languages

import androidx.room.ColumnInfo

data class SecondLanguageRequest(
    @ColumnInfo("second_language")
    val secondLanguage: Int
)
