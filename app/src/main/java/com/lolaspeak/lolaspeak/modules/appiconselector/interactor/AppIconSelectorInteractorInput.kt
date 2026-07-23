package com.lolaspeak.lolaspeak.modules.appiconselector.interactor

interface AppIconSelectorInteractorInput {
    fun close()
    fun initialize()
    fun applySelectedIcon()
    fun setSelectedIconId(iconId: Int)
}
