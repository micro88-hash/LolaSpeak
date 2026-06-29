package com.lolaspeak.lolaspeak.modules.firstlaunch.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import io.sentry.protocol.User
import java.lang.ref.WeakReference
import java.util.List
class FirstLaunchPresenter : FirstLaunchPresenterInput {
    private var k: ,
    fun FirstLaunchPresenter(activity: WeakReference<FirstLaunchActivityInput>): public {
        activity = activity
    }
    fun presentPager(pages: List<FirstLaunchPageItem>): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayPager(pages)
    }
    fun presentScreen(index: Int): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayScreen(index)
    }
    fun requestNotificationPermission(): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.requestNotification()
    }
    fun presentHowDidYouFindStep(): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayHowDidYouFindStep()
    }
    fun presentPersonalizingStep(position: Int, topics: List<Topic>): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayPersonalizingStep(position, topics)
    }
    fun presentNameStep(position: Int): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayNameStep(position)
    }
    fun presentWelcomeAboardHeader(position: Int, username: String): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayWelcomeAboardHeader(position, username)
    }
    fun presentWelcomeVideoPlay(position: Int): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayWelcomeVideoPlay(position)
    }
    fun presentWelcomeVideoPause(position: Int): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayWelcomeVideoPause(position)
    }
    fun presentGoodHandsStep(position: Int): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayGoodHandsStep(position)
    }
    fun presentGoodHandsVideoPause(position: Int): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayGoodHandsVideoPause(position)
    }
    fun presentGoodCompanyStep(position: Int): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayGoodCompanyStep(position)
    }
    fun presentSummaryStep(position: Int, username: String, englishLevel: EnglishLevel, practiceGoal: PracticeGoal, currentLanguage: String, currentLanguageName: String, struggleItems: List<FirstLaunchSummaryListItem>, whysItems: List<FirstLaunchSummaryListItem>, topicItems: List<FirstLaunchSummaryListItem>, howsItems: List<FirstLaunchSummaryListItem>): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displaySummaryStep(position, username, englishLevel, practiceGoal, currentLanguage, currentLanguageName, struggleItems, whysItems, topicItems, howsItems)
    }
    fun presentContinueButtonAsStart(showStartText: Boolean): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayContinueButtonAsStart(showStartText)
    }
    fun presentContinueButtonEnabled(enabled: Boolean): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayContinueButtonEnabled(enabled)
    }
    fun presentSkipButtonVisible(visible: Boolean): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displaySkipButtonVisible(visible)
    }
    fun presentBackButtonVisible(visible: Boolean): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayBackButtonVisible(visible)
    }
    fun presentTips(tips: List<TipData>): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayTips(tips)
    }
    fun presentLanguageTest(showExtendedTest: Boolean): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayLanguageTest(showExtendedTest)
    }
    fun presentEstimatedResults(practiceGoal: PracticeGoal, engagementRate: Float, ageTitle: String, howId: Integer, userLevel: String): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayEstimatedResults(practiceGoal, engagementRate, ageTitle, howId, userLevel)
    }
    fun presentKeyboardStateChanged(position: Int, visible: Boolean): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayKeyboardStateChanged(position, visible)
    }
    fun presentEnglishLevelChangedBroadcast(englishLevel: EnglishLevel): Unit {
        val firstLaunchActivityInput: FirstLaunchActivityInput = activity.get()
        if (firstLaunchActivityInput != null) {
        firstLaunchActivityInput.displayEnglishLevelChangedBroadcast(englishLevel)
    }
}
