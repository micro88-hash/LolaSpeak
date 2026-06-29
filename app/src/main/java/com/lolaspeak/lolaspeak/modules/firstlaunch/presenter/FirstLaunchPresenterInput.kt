package com.lolaspeak.lolaspeak.modules.firstlaunch.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import io.sentry.protocol.User
import java.util.List
interface FirstLaunchPresenterInput {

    fun presentBackButtonVisible(visible: Boolean): Unit
    fun presentContinueButtonAsStart(showStartText: Boolean): Unit
    fun presentContinueButtonEnabled(enabled: Boolean): Unit
    fun presentEnglishLevelChangedBroadcast(englishLevel: EnglishLevel): Unit
    fun presentEstimatedResults(practiceGoal: PracticeGoal, engagementRate: Float, ageTitle: String, howId: Integer, userLevel: String): Unit
    fun presentGoodCompanyStep(position: Int): Unit
    fun presentGoodHandsStep(position: Int): Unit
    fun presentGoodHandsVideoPause(position: Int): Unit
    fun presentHowDidYouFindStep(): Unit
    fun presentKeyboardStateChanged(position: Int, visible: Boolean): Unit
    fun presentLanguageTest(showExtendedTest: Boolean): Unit
    fun presentNameStep(position: Int): Unit
    fun presentPager(pages: List<FirstLaunchPageItem>): Unit
    fun presentPersonalizingStep(position: Int, topics: List<Topic>): Unit
    fun presentScreen(index: Int): Unit
    fun presentSkipButtonVisible(visible: Boolean): Unit
    fun presentSummaryStep(position: Int, username: String, englishLevel: EnglishLevel, practiceGoal: PracticeGoal, currentLanguage: String, currentLanguageName: String, struggleItems: List<FirstLaunchSummaryListItem>, whysItems: List<FirstLaunchSummaryListItem>, topicItems: List<FirstLaunchSummaryListItem>, howsItems: List<FirstLaunchSummaryListItem>): Unit
    fun presentTips(tips: List<TipData>): Unit
    fun presentWelcomeAboardHeader(position: Int, username: String): Unit
    fun presentWelcomeVideoPause(position: Int): Unit
    fun presentWelcomeVideoPlay(position: Int): Unit
    fun requestNotificationPermission(): Unit
}
