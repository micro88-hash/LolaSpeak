package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import androidx.room.ColumnInfo

data class HowDidYouFindRequest(
    @ColumnInfo("how_you_find")
    val howYouFind: Int,
)
