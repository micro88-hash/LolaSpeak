package com.lolaspeak.lolaspeak.modules.appiconselector.interactor



interface AppIconSelectorInteractorInput {

    fun applySelectedIcon(): Unit
    fun close(): Unit
    fun initialize(): Unit
    fun setSelectedIconId(iconId: Int): Unit
}
