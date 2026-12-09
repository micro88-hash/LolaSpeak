package com.lolaspeak.lolaspeak.modules.languages.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem

interface LanguagesInteractorInput {
    fun initialize(userLanguages: List<String>)
    fun chooseLanguage(item: FirstLaunchListItem)
    fun requestApply()
    fun requestClose()
}
