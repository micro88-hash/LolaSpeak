package com.lolaspeak.lolaspeak.modules.appiconselector.fragment

import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem
import java.util.List
interface AppIconSelectorFragmentInput {

    fun close(): Unit
    fun displayIconChange(selectedIconId: Int): Unit
    fun displayIcons(models: List<AppIconItem>): Unit
}
