package com.lolaspeak.lolaspeak.modules.firstlaunch.activity

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import io.sentry.protocol.User
import java.util.List
interface FirstLaunchActivityInput {

    fun displayBackButtonVisible(visible: Boolean): Unit
    fun displayContinueButtonAsStart(showStartText: Boolean): Unit
    fun displayContinueButtonEnabled(enabled: Boolean): Unit
    fun displayEnglishLevelChangedBroadcast(englishLevel: EnglishLevel): Unit
    fun displayEstimatedResults(practiceGoal: PracticeGoal, engagementRate: Float, ageTitle: String, howId: Integer, userLevel: String): Unit
    fun displayGoodCompanyStep(position: Int): Unit
    fun displayGoodHandsStep(position: Int): Unit
    fun displayGoodHandsVideoPause(position: Int): Unit
    fun displayHowDidYouFindStep(): Unit
    fun displayKeyboardStateChanged(position: Int, visible: Boolean): Unit
    fun displayLanguageTest(showExtendedTest: Boolean): Unit
    fun displayNameStep(position: Int): Unit
    fun displayPager(pages: List<FirstLaunchPageItem>): Unit
    fun displayPersonalizingStep(position: Int, topics: List<Topic>): Unit
    fun displayScreen(step: Int): Unit
    fun displaySkipButtonVisible(visible: Boolean): Unit
    fun displaySummaryStep(position: Int, username: String, englishLevel: EnglishLevel, practiceGoal: PracticeGoal, currentLanguage: String, currentLanguageName: String, struggleItems: List<FirstLaunchSummaryListItem>, whysItems: List<FirstLaunchSummaryListItem>, topicItems: List<FirstLaunchSummaryListItem>, howsItems: List<FirstLaunchSummaryListItem>): Unit
    fun displayTips(tips: List<TipData>): Unit
    fun displayWelcomeAboardHeader(position: Int, name: String): Unit
    fun displayWelcomeVideoPause(position: Int): Unit
    fun displayWelcomeVideoPlay(position: Int): Unit
    fun requestNotification(): Unit
}
