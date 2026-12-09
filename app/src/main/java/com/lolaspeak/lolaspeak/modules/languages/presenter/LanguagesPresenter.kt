package com.lolaspeak.lolaspeak.modules.languages.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivityInput
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import java.lang.ref.WeakReference

class LanguagesPresenter(
    private val activity: WeakReference<LanguagesActivityInput>
) : LanguagesPresenterInput {

    override fun presentSkipButtonState(visible: Boolean) {
        activity.get()?.displaySkipButtonState(visible)
    }

    override fun presentHeadersAndList(screenType: LanguagesScreenType) {
        activity.get()?.displayHeadersAndList(screenType)
    }

    override fun presentLanguages(languageList: List<FirstLaunchListItem>) {
        activity.get()?.displayLanguages(languageList)
    }

    override fun presentMainActivity(isFirstStart: Boolean) {
        activity.get()?.displayMainActivity(isFirstStart)
    }

    override fun presentContinueButtonEnabledState(enabled: Boolean) {
        activity.get()?.displayContinueButtonEnabledState(enabled)
    }

    override fun presentActivityResult() {
        activity.get()?.displayActivityResult()
    }

    override fun close() {
        activity.get()?.close()
    }
}
