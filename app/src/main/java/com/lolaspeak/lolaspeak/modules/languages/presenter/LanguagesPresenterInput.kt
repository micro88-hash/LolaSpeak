package com.lolaspeak.lolaspeak.modules.languages.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import java.util.List
interface LanguagesPresenterInput {

    fun close(): Unit
    fun presentActivityResult(): Unit
    fun presentContinueButtonEnabledState(enabled: Boolean): Unit
    fun presentHeadersAndList(screenType: LanguagesScreenType): Unit
    fun presentLanguages(languageList: List<FirstLaunchListItem>): Unit
    fun presentMainActivity(isFirstStart: Boolean): Unit
    fun presentSkipButtonState(visible: Boolean): Unit
}
