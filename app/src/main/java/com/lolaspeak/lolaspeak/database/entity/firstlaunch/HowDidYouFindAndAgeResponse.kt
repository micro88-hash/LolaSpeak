package com.lolaspeak.lolaspeak.database.entity.firstlaunch


data class HowDidYouFindAndAgeResponse(
    val data: Data
) {
    data class Data(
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
