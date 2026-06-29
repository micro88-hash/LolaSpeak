package com.lolaspeak.lolaspeak.modules.journey.interactor

import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.List
interface JourneyInteractorInput {

    fun onFirstPaywallClosed(): Unit
    fun onPause(): Unit
    fun onResume(): Unit
    fun onViewCreated(): Unit
    fun openJourneyItem(item: JourneyItem): Unit
    fun requestCompetitionStart(source: LeaderboardSource): Unit
    fun requestGiftPurchaseScreen(): Unit
    fun requestJourneySettingsActivity(): Unit
    fun requestLeaderboard(): Unit
    fun requestNextSection(nextSection: JourneyNextSectionItem): Unit
    fun requestPaywall(source: Source): Unit
    fun requestProfile(scrollToStreak: Boolean): Unit
    fun requestScrollToCurrentItem(fromPosition: Int): Unit
    fun requestSectionDataOld(firstVisibleItemPosition: Int): Unit
    fun requestSectionsList(): Unit
    fun requestSelectedWordsPractice(wordsToLearn: List<Integer>): Unit
    fun selectedEnglishLevelChanged(): Unit
    fun sendFiveStarRateResult(result: Int, requestJourneySettings: Boolean, requestToDisableItemType: Boolean): Unit
    fun sendFiveStarRateSkip(): Unit
    fun setCanShowWidgetPicker(canShowWidgetPicker: Boolean): Unit
    fun setCurrentSectionId(selectedSectionId: Int): Unit
    fun setReturnedFromPractice(): Unit
    fun showFiveStarRateFeedback(): Unit
    fun trackDailyWordsWidgetModalResult(result: Boolean): Unit
    fun trackFiveStarRateExtendedUIEvent(): Unit
}
