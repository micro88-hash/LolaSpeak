package com.lolaspeak.lolaspeak.modules.languages.activity

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import java.util.List
interface LanguagesActivityInput {

    fun close(): Unit
    fun displayActivityResult(): Unit
    fun displayContinueButtonEnabledState(enabled: Boolean): Unit
    fun displayHeadersAndList(screenType: LanguagesScreenType): Unit
    fun displayLanguages(languageList: List<FirstLaunchListItem>): Unit
    fun displayMainActivity(isFirstStart: Boolean): Unit
    fun displaySkipButtonState(visible: Boolean): Unit
}
