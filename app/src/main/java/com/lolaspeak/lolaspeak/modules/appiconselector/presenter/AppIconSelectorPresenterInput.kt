package com.lolaspeak.lolaspeak.modules.appiconselector.presenter

import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem

interface AppIconSelectorPresenterInput {
    fun close()
    fun presentIconChange(selectedIconId: Int)
    fun presentIcons(models: List<AppIconItem>)
}
