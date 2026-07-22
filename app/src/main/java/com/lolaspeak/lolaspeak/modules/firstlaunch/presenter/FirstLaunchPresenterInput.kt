package com.lolaspeak.lolaspeak.modules.firstlaunch.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import com.lolaspeak.lolaspeak.networking.model.tips.TipData

interface FirstLaunchPresenterInput {

    fun presentPager(pages: List<FirstLaunchPageItem>)
    fun presentScreen(index: Int)
    fun requestNotificationPermission()
    fun presentHowDidYouFindStep()
    fun presentPersonalizingStep(position: Int, topics: List<Topic>)
    fun presentNameStep(position: Int)
    fun presentWelcomeAboardHeader(position: Int, username: String)
    fun presentWelcomeVideoPlay(position: Int)
    fun presentWelcomeVideoPause(position: Int)
    fun presentGoodHandsStep(position: Int)
    fun presentGoodHandsVideoPause(position: Int)
    fun presentGoodCompanyStep(position: Int)
    fun presentSummaryStep(position: Int, username: String, englishLevel: EnglishLevel, practiceGoal: PracticeGoal, currentLanguage: String, currentLanguageName: String, struggleItems: List<FirstLaunchSummaryListItem>, whysItems: List<FirstLaunchSummaryListItem>, topicItems: List<FirstLaunchSummaryListItem>, howsItems: List<FirstLaunchSummaryListItem>)
    fun presentContinueButtonAsStart(showStartText: Boolean)
    fun presentContinueButtonEnabled(enabled: Boolean)
    fun presentSkipButtonVisible(visible: Boolean)
    fun presentBackButtonVisible(visible: Boolean)
    fun presentTips(tips: List<TipData>)
    fun presentLanguageTest(showExtendedTest: Boolean)
    fun presentEstimatedResults(practiceGoal: PracticeGoal, engagementRate: Float, ageTitle: String?, howId: Int?, userLevel: String)
    fun presentKeyboardStateChanged(position: Int, visible: Boolean)
    fun presentEnglishLevelChangedBroadcast(englishLevel: EnglishLevel)
}
