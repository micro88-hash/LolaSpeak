package com.lolaspeak.lolaspeak.modules.languages.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import java.util.List
interface LanguagesInteractorInput {

    fun chooseLanguage(item: FirstLaunchListItem): Unit
    fun initialize(userLanguages: List<String>): Unit
    fun requestApply(): Unit
    fun requestClose(): Unit
}
