package com.lolaspeak.lolaspeak.modules.firstlaunch.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import java.lang.ref.WeakReference

class FirstLaunchPresenter(
    private val activity: WeakReference<FirstLaunchActivityInput>
) : FirstLaunchPresenterInput {

    override fun presentPager(pages: List<FirstLaunchPageItem>) {
        activity.get()?.displayPager(pages)
    }

    override fun presentScreen(index: Int) {
        activity.get()?.displayScreen(index)
    }

    override fun requestNotificationPermission() {
        activity.get()?.requestNotification()
    }

    override fun presentHowDidYouFindStep() {
        activity.get()?.displayHowDidYouFindStep()
    }

    override fun presentPersonalizingStep(position: Int, topics: List<Topic>) {
        activity.get()?.displayPersonalizingStep(position, topics)
    }

    override fun presentNameStep(position: Int) {
        activity.get()?.displayNameStep(position)
    }

    override fun presentWelcomeAboardHeader(position: Int, username: String) {
        activity.get()?.displayWelcomeAboardHeader(position, username)
    }

    override fun presentWelcomeVideoPlay(position: Int) {
        activity.get()?.displayWelcomeVideoPlay(position)
    }

    override fun presentWelcomeVideoPause(position: Int) {
        activity.get()?.displayWelcomeVideoPause(position)
    }

    override fun presentGoodHandsStep(position: Int) {
        activity.get()?.displayGoodHandsStep(position)
    }

    override fun presentGoodHandsVideoPause(position: Int) {
        activity.get()?.displayGoodHandsVideoPause(position)
    }

    override fun presentGoodCompanyStep(position: Int) {
        activity.get()?.displayGoodCompanyStep(position)
    }

    override fun presentSummaryStep(position: Int, username: String, englishLevel: EnglishLevel, practiceGoal: PracticeGoal, currentLanguage: String, currentLanguageName: String, struggleItems: List<FirstLaunchSummaryListItem>, whysItems: List<FirstLaunchSummaryListItem>, topicItems: List<FirstLaunchSummaryListItem>, howsItems: List<FirstLaunchSummaryListItem>) {
        activity.get()?.displaySummaryStep(position, username, englishLevel, practiceGoal, currentLanguage, currentLanguageName, struggleItems, whysItems, topicItems, howsItems)
    }

    override fun presentContinueButtonAsStart(showStartText: Boolean) {
        activity.get()?.displayContinueButtonAsStart(showStartText)
    }

    override fun presentContinueButtonEnabled(enabled: Boolean) {
        activity.get()?.displayContinueButtonEnabled(enabled)
    }

    override fun presentSkipButtonVisible(visible: Boolean) {
        activity.get()?.displaySkipButtonVisible(visible)
    }

    override fun presentBackButtonVisible(visible: Boolean) {
        activity.get()?.displayBackButtonVisible(visible)
    }

    override fun presentTips(tips: List<TipData>) {
        activity.get()?.displayTips(tips)
    }

    override fun presentLanguageTest(showExtendedTest: Boolean) {
        activity.get()?.displayLanguageTest(showExtendedTest)
    }

    override fun presentEstimatedResults(practiceGoal: PracticeGoal, engagementRate: Float, ageTitle: String?, howId: Int?, userLevel: String) {
        activity.get()?.displayEstimatedResults(practiceGoal, engagementRate, ageTitle, howId, userLevel)
    }

    override fun presentKeyboardStateChanged(position: Int, visible: Boolean) {
        activity.get()?.displayKeyboardStateChanged(position, visible)
    }

    override fun presentEnglishLevelChangedBroadcast(englishLevel: EnglishLevel) {
        activity.get()?.displayEnglishLevelChangedBroadcast(englishLevel)
    }
}
