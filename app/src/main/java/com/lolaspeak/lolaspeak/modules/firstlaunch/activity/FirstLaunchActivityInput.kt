package com.lolaspeak.lolaspeak.modules.firstlaunch.activity

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import com.lolaspeak.lolaspeak.networking.model.tips.TipData

interface FirstLaunchActivityInput {

    fun displayPager(pages: List<FirstLaunchPageItem>)

    fun displayScreen(step: Int)

    fun requestNotification()

    fun displayHowDidYouFindStep()

    fun displayPersonalizingStep(position: Int, topics: List<Topic>)

    fun displayNameStep(position: Int)

    fun displayWelcomeAboardHeader(position: Int, name: String)

    fun displayWelcomeVideoPlay(position: Int)

    fun displayWelcomeVideoPause(position: Int)

    fun displayGoodHandsStep(position: Int)

    fun displayGoodHandsVideoPause(position: Int)

    fun displayGoodCompanyStep(position: Int)

    fun displaySummaryStep(
        position: Int,
        username: String,
        englishLevel: EnglishLevel,
        practiceGoal: PracticeGoal,
        currentLanguage: String,
        currentLanguageName: String,
        struggleItems: List<FirstLaunchSummaryListItem>,
        whysItems: List<FirstLaunchSummaryListItem>,
        topicItems: List<FirstLaunchSummaryListItem>,
        howsItems: List<FirstLaunchSummaryListItem>
    )

    fun displayContinueButtonAsStart(showStartText: Boolean)

    fun displayContinueButtonEnabled(enabled: Boolean)

    fun displaySkipButtonVisible(visible: Boolean)

    fun displayBackButtonVisible(visible: Boolean)

    fun displayTips(tips: List<TipData>)

    fun displayLanguageTest(showExtendedTest: Boolean)

    fun displayEstimatedResults(
        practiceGoal: PracticeGoal,
        engagementRate: Float,
        ageTitle: String?,
        howId: Int?,
        userLevel: String
    )

    fun displayKeyboardStateChanged(position: Int, visible: Boolean)

    fun displayEnglishLevelChangedBroadcast(englishLevel: EnglishLevel)
}
