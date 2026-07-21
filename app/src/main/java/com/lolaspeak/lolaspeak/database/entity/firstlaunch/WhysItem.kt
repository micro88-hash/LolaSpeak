package com.lolaspeak.lolaspeak.database.entity.firstlaunch

data class WhysItem(
    val id: Int,
    val title: String,
    val position: Int,
    val image: String?,
    val published: Boolean,
    val selected: Boolean?,
)
