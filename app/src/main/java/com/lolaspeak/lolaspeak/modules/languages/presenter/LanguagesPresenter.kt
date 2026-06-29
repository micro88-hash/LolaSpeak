package com.lolaspeak.lolaspeak.modules.languages.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivityInput
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import java.lang.ref.WeakReference
import java.util.List
class LanguagesPresenter : LanguagesPresenterInput {
    private var xi: ,
    fun LanguagesPresenter(activity: WeakReference<LanguagesActivityInput>): public {
        activity = activity
    }
    fun presentSkipButtonState(visible: Boolean): Unit {
        val languagesActivityInput: LanguagesActivityInput = activity.get()
        if (languagesActivityInput != null) {
        languagesActivityInput.displaySkipButtonState(visible)
    }
    fun presentHeadersAndList(screenType: LanguagesScreenType): Unit {
        val languagesActivityInput: LanguagesActivityInput = activity.get()
        if (languagesActivityInput != null) {
        languagesActivityInput.displayHeadersAndList(screenType)
    }
    fun presentLanguages(languageList: List<FirstLaunchListItem>): Unit {
        val languagesActivityInput: LanguagesActivityInput = activity.get()
        if (languagesActivityInput != null) {
        languagesActivityInput.displayLanguages(languageList)
    }
    fun presentMainActivity(isFirstStart: Boolean): Unit {
        val languagesActivityInput: LanguagesActivityInput = activity.get()
        if (languagesActivityInput != null) {
        languagesActivityInput.displayMainActivity(isFirstStart)
    }
    fun presentContinueButtonEnabledState(enabled: Boolean): Unit {
        val languagesActivityInput: LanguagesActivityInput = activity.get()
        if (languagesActivityInput != null) {
        languagesActivityInput.displayContinueButtonEnabledState(enabled)
    }
    fun presentActivityResult(): Unit {
        val languagesActivityInput: LanguagesActivityInput = activity.get()
        if (languagesActivityInput != null) {
        languagesActivityInput.displayActivityResult()
    }
    fun close(): Unit {
        val languagesActivityInput: LanguagesActivityInput = activity.get()
        if (languagesActivityInput != null) {
        languagesActivityInput.close()
    }
}
