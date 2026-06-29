package com.lolaspeak.lolaspeak.modules.unitcompleted.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPage
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPageType
import com.lolaspeak.lolaspeak.modules.unitcompleted.presenter.UnitCompletedPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.ArrayList
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class UnitCompletedInteractor : UnitCompletedInteractorInput, CoroutineScope {
    private var k: ,
    private var earnedAwards: List<AchievementItem>
    private val leaderboardNetworking: LeaderboardNetworkingInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val pages: List<UnitCompletedPage>
    private val presenter: UnitCompletedPresenterInput
    private val profileNetworking: ProfileNetworkingInput
    private val sectionImage: String
    private val sectionLessons: Int
    private val sectionName: String
    private val sectionNumber: Int
    private val showSectionCompleted: Boolean
    private val unitNumber: Int
    private var mv: 3,
    private var iArr: Array<Int>
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun UnitCompletedInteractor(presenter: UnitCompletedPresenterInput, profileNetworking: ProfileNetworkingInput, leaderboardNetworking: LeaderboardNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput, i: Int, z: Boolean, i2: Int, sectionName: String, sectionImage: String, i3: Int): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        profileNetworking = profileNetworking
        leaderboardNetworking = leaderboardNetworking
        mixpanelAnalytics = mixpanelAnalytics
        unitNumber = i
        showSectionCompleted = z
        sectionNumber = i2
        sectionName = sectionName
        sectionImage = sectionImage
        sectionLessons = i3
        earnedAwards = emptyList()
        pages = ArrayList()
    }
    fun initialize(): Unit {
        launch(this, Dispatchers.getIO(), null, UnitCompletedInteractor$initialize$1(this, null), 2, null)
    }
    fun shareUnitCompleted(imageUrl: String): Unit {
        presenter.shareAchievement(imageUrl)
        mixpanelAnalytics.ACHIEVEMENTS_SHARE_TODAY_COMPLETED(unitNumber)
    }
    fun shareAchievement(item: AchievementItem): Unit {
        presenter.shareAchievement(item.getShareImage())
        mixpanelAnalytics.ACHIEVEMENTS_SHARE_ACHIEVEMENT(item.getKind())
    }
    fun onPageSelected(position: Int): Unit {
        val unitCompletedPage: UnitCompletedPage = (UnitCompletedPage) getOrNull(pages, position)
        if (unitCompletedPage == null) {
        return
        val i: Int = WhenMappings.$EnumSwitchMapping$0[unitCompletedPage.getType().ordinal()]
        if (i == 1) {
        mixpanelAnalytics.ACHIEVEMENTS_VIEW_TODAY_COMPLETED(unitNumber)
        return
        if (i != 2) {
        if (i == 3) {
        if (unitCompletedPage.getEarnedAward() != null) {
        mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.UNIT_COMPLETED, unitCompletedPage.getEarnedAward().getKind(), unitCompletedPage.getEarnedAward().getLevel())
        } else if (i == 4) {
        mixpanelAnalytics.ACHIEVEMENTS_VIEW_TODAY_COMPLETED_AWARD_PROGRESS_LIST()
        } else {
        if (i != 5) {
        throw NoWhenBranchMatchedException()
        mixpanelAnalytics.LEADERBOARD_TABLE_VIEW(LeaderboardSource.UNIT_COMPLETED)
    }
    fun close(): Unit {
        presenter.close()
    }
}
