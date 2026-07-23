package com.lolaspeak.lolaspeak.modules.appiconselector.fragment

import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem

interface AppIconSelectorFragmentInput {
    fun close()
    fun displayIconChange(selectedIconId: Int)
    fun displayIcons(models: List<AppIconItem>)
}
