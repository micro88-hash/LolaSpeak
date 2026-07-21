package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import androidx.room.ColumnInfo

data class HowDidYouFindAndAgeResponse(
    val data: Data
) {
    data class Data(
        @ColumnInfo("how_you_find")
        val howYouFind: List<Item>,
        val age: List<Item>,
    )

    data class Item(
        val id: Int,
        val title: String,
        val position: Int,
        val image: String?,
        val published: Boolean,
        val selected: Boolean,
    )
}
