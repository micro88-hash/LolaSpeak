package com.lolaspeak.lolaspeak.modules.languages.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType

interface LanguagesPresenterInput {
    fun presentSkipButtonState(visible: Boolean)
    fun presentHeadersAndList(screenType: LanguagesScreenType)
    fun presentLanguages(languageList: List<FirstLaunchListItem>)
    fun presentMainActivity(isFirstStart: Boolean)
    fun presentContinueButtonEnabledState(enabled: Boolean)
    fun presentActivityResult()
    fun close()
}
