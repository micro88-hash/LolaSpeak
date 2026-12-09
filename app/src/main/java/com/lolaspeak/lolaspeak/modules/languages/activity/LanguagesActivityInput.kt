package com.lolaspeak.lolaspeak.modules.languages.activity

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType

interface LanguagesActivityInput {
    fun displaySkipButtonState(visible: Boolean)
    fun displayHeadersAndList(screenType: LanguagesScreenType)
    fun displayLanguages(languageList: List<FirstLaunchListItem>)
    fun displayMainActivity(isFirstStart: Boolean)
    fun displayContinueButtonEnabledState(enabled: Boolean)
    fun displayActivityResult()
    fun close()
}
