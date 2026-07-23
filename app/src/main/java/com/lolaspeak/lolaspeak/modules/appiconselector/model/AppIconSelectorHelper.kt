package com.lolaspeak.lolaspeak.modules.appiconselector.model

import com.lolaspeak.lolaspeak.R

object AppIconSelectorHelper {

    val appIcons: List<AppIcon> = listOf(
        AppIcon(
            -1,
            "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityDefaultIcon",
            R.drawable.icon_lola_default
        ),
        AppIcon(
            0,
            "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon0",
            R.drawable.icon_lola_0
        ),
        AppIcon(
            1,
            "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon1",
            R.drawable.icon_lola_1
        ),
        AppIcon(
            2,
            "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon2",
            R.drawable.icon_lola_2
        ),
        AppIcon(
            3,
            "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon3",
            R.drawable.icon_lola_3
        ),
        AppIcon(
            4,
            "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon4",
            R.drawable.icon_lola_4
        )
    )

    fun hasIcon(iconId: Int): Boolean {
        return appIcons.indexOfFirst { it.id == iconId } != -1
    }

    fun getIconData(iconId: Int): AppIcon {
        return appIcons.firstOrNull { it.id == iconId } ?: appIcons.first()
    }

    fun getAvailableIcons(lastAvailableIconNumber: Int): List<AppIcon> {
        return if (lastAvailableIconNumber >= 0) {
            appIcons.takeWhile { it.id <= lastAvailableIconNumber }
        } else {
            emptyList()
        }
    }
}
