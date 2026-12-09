package com.lolaspeak.lolaspeak.modules.unitcompleted.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.LeaderboardData
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.SectionData
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPage
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPageType
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitData
import com.lolaspeak.lolaspeak.modules.unitcompleted.presenter.UnitCompletedPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class UnitCompletedInteractor(
    private val presenter: UnitCompletedPresenterInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val leaderboardNetworking: LeaderboardNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val unitNumber: Int,
    private val showSectionCompleted: Boolean,
    private val sectionNumber: Int,
    private val sectionName: String,
    private val sectionImage: String,
    private val sectionLessons: Int
) : UnitCompletedInteractorInput, CoroutineScope by MainScope() {

    private var earnedAwards: List<AchievementItem> = emptyList()
    private val pages: MutableList<UnitCompletedPage> = mutableListOf()

    override fun initialize() {
        launch(Dispatchers.IO) {
            val achievementsProgressDeferred = async {
                profileNetworking.getAchievementsProgress()
            }
            val leaderboardDeferred = async {
                leaderboardNetworking.getLeaderboard()
            }
            val achievementsProgressData = achievementsProgressDeferred.await()
            val leaderboardData = leaderboardDeferred.await()

            if (achievementsProgressData == null) {
                close()
                return@launch
            }

            earnedAwards = achievementsProgressData.completed.map { AchievementItem(it) }
            val awardsInProgress = achievementsProgressData.inProgress.map { AchievementItem(it) }

            val sectionData = if (showSectionCompleted) {
                SectionData(sectionNumber, sectionName, sectionImage, sectionLessons)
            } else {
                null
            }

            var showLeaderboard = false
            var leaderboardEndTimestamp = 0L
            var leaderboardLeagues: List<LeaderboardLeagueItem> = emptyList()
            var leaderboardUsers: List<LeaderboardUserItem> = emptyList()

            if (leaderboardData?.data != null) {
                showLeaderboard = leaderboardData.assigned
                leaderboardEndTimestamp = leaderboardData.endTimestamp * 1000L
                leaderboardLeagues = leaderboardData.data.leagues.map { LeaderboardLeagueItem(it) }
                leaderboardUsers = leaderboardData.data.users.map { LeaderboardUserItem(it) }
            }

            pages.add(
                UnitCompletedPage(
                    type = UnitCompletedPageType.UNIT_COMPLETED,
                    unitData = UnitData(unitNumber = unitNumber, shareImageUrl = "")
                )
            )

            if (sectionData != null) {
                pages.add(
                    UnitCompletedPage(
                        type = UnitCompletedPageType.SECTION_COMPLETED,
                        sectionData = sectionData
                    )
                )
            }

            for (earnedAward in earnedAwards) {
                pages.add(
                    UnitCompletedPage(
                        type = UnitCompletedPageType.EARNED_AWARD,
                        earnedAward = earnedAward
                    )
                )
            }

            awardsInProgress.takeIf { it.isNotEmpty() }?.let { inProgress ->
                pages.add(
                    UnitCompletedPage(
                        type = UnitCompletedPageType.AWARDS_IN_PROGRESS,
                        awardsInProgress = inProgress
                    )
                )
            }

            if (showLeaderboard) {
                pages.add(
                    UnitCompletedPage(
                        type = UnitCompletedPageType.LEADERBOARD,
                        leaderboardData = LeaderboardData(
                            leaderboardEndTimestamp,
                            leaderboardLeagues,
                            leaderboardUsers
                        )
                    )
                )
            }

            withContext(Dispatchers.Main) {
                presenter.presentViewPager(pages)
            }
            // Analytics continues on IO (outer dispatcher after Main resume)
            mixpanelAnalytics.ACHIEVEMENTS_VIEW_TODAY_COMPLETED(unitNumber)
        }
    }

    override fun shareUnitCompleted(imageUrl: String) {
        presenter.shareAchievement(imageUrl)
        mixpanelAnalytics.ACHIEVEMENTS_SHARE_TODAY_COMPLETED(unitNumber)
    }

    override fun shareAchievement(item: AchievementItem) {
        presenter.shareAchievement(item.shareImage)
        mixpanelAnalytics.ACHIEVEMENTS_SHARE_ACHIEVEMENT(item.kind)
    }

    override fun onPageSelected(position: Int) {
        val page = pages.getOrNull(position) ?: return
        when (page.type) {
            UnitCompletedPageType.UNIT_COMPLETED ->
                mixpanelAnalytics.ACHIEVEMENTS_VIEW_TODAY_COMPLETED(unitNumber)
            UnitCompletedPageType.SECTION_COMPLETED -> Unit
            UnitCompletedPageType.EARNED_AWARD -> {
                val earnedAward = page.earnedAward
                if (earnedAward != null) {
                    mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                        Source.UNIT_COMPLETED,
                        earnedAward.kind,
                        earnedAward.level
                    )
                }
            }
            UnitCompletedPageType.AWARDS_IN_PROGRESS ->
                mixpanelAnalytics.ACHIEVEMENTS_VIEW_TODAY_COMPLETED_AWARD_PROGRESS_LIST()
            UnitCompletedPageType.LEADERBOARD ->
                mixpanelAnalytics.LEADERBOARD_TABLE_VIEW(LeaderboardSource.UNIT_COMPLETED)
        }
    }

    override fun close() {
        presenter.close()
    }
}
