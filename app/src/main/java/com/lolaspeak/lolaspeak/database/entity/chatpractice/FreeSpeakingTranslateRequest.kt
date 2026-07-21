package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.ColumnInfo

data class FreeSpeakingTranslateRequest(
    @ColumnInfo("origin_text")
    val originText: String
)
