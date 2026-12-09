package com.lolaspeak.lolaspeak.modules.firstlaunch.model

data class FirstLaunchListItem(
    val id: Int,
    val value: String,
    val label: String,
    val labelResource: Int,
    val selected: Boolean,
    val iconUrl: String,
    val iconResource: Int,
    val centerText: Boolean = false,
    val showCheckBox: Boolean = true,
    val showIcon: Boolean = true
)
