package com.lolaspeak.lolaspeak.modules.halloffame.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.progress.Achievement
import com.lolaspeak.lolaspeak.networking.model.progress.LoscarAwardItem
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HallOfFameInteractor(
    private val presenter: HallOfFamePresenterInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
) : HallOfFameInteractorInput, CoroutineScope by MainScope() {

    private var loscarAwardsItems: List<AchievementItem> = emptyList()
    private var lordOfTimeItems: List<AchievementItem> = emptyList()
    private var pronunciationGuruItems: List<AchievementItem> = emptyList()
    private var speakingMasterItems: List<AchievementItem> = emptyList()
    private var streakPowerItems: List<AchievementItem> = emptyList()
    private var initializationJob: Job? = null
    private var isInitialized = false

    override fun onResume() {
        updateData()
    }

    private fun updateData() {
        if (!isInitialized) {
            presenter.presentLoaderState(true)
        }
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val progressDataDeferred = async {
                profileNetworking.getProgressData()
            }
            val progressData = progressDataDeferred.await()
            if (progressData != null) {
                isInitialized = true
                loscarAwardsItems = getLoscarAwardsItems(progressData.achievements.loscarAward)
                lordOfTimeItems = getAchievementItems(
                    AchievementKind.LORD_OF_TIME,
                    progressData.achievements.lordOfTime
                )
                pronunciationGuruItems = getAchievementItems(
                    AchievementKind.PRONUNCIATION_GURU,
                    progressData.achievements.pronunciationGuru
                )
                speakingMasterItems = getAchievementItems(
                    AchievementKind.SPEAKING_MASTER,
                    progressData.achievements.speakingMaster
                )
                streakPowerItems = getAchievementItems(
                    AchievementKind.STREAKS_POWER,
                    progressData.achievements.streakPower
                )
                withContext(Dispatchers.Main) {
                    val loscarAwards = addSeeMoreItem(loscarAwardsItems)
                    val lordOfTime = addSeeMoreItem(lordOfTimeItems)
                    val pronunciationGuru = addSeeMoreItem(pronunciationGuruItems)
                    val speakingMaster = addSeeMoreItem(speakingMasterItems)
                    val streakPower = addSeeMoreItem(streakPowerItems)
                    presenter.presentLoscarAwards(loscarAwards)
                    presenter.presentLordOfTime(lordOfTime)
                    presenter.presentPronunciationGuru(pronunciationGuru)
                    presenter.presentSpeakingMaster(speakingMaster)
                    presenter.presentStreakPower(streakPower)
                    presenter.presentLoaderState(false)
                }
            }
        }
    }

    private fun getAchievementItems(
        kind: AchievementKind,
        achievements: List<Achievement>
    ): List<AchievementItem> {
        return achievements.mapIndexed { index, achievement ->
            AchievementItem(
                kind = kind,
                state = AchievementState.parse(achievement.state),
                image = achievement.image ?: "",
                bigImage = achievement.bigImage ?: "",
                shareImage = achievement.shareImage ?: "",
                currentAmount = achievement.amount,
                totalAmount = achievement.totalAmount,
                level = index + 1
            )
        }
    }

    private fun addSeeMoreItem(items: List<AchievementItem>): List<AchievementItem> {
        return items.toList()
    }

    private fun getLoscarAwardsItems(
        loscarAwardItems: List<LoscarAwardItem>
    ): List<AchievementItem> {
        return loscarAwardItems.map { loscarAwardItem ->
            AchievementItem(
                kind = AchievementKind.LOSCAR_AWARDS,
                image = loscarAwardItem.titleImage ?: "",
                currentAmount = loscarAwardItem.completedEpisodesCount,
                totalAmount = loscarAwardItem.episodesCount,
                courseId = loscarAwardItem.courseId
            )
        }
    }

    override fun openAchievement(item: AchievementItem) {
        if (item.kind == AchievementKind.LOSCAR_AWARDS) {
            presenter.presentCourse(item.courseId)
            return
        }
        if (item.state == AchievementState.COMPLETED) {
            presenter.presentAchievement(item, false)
            mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                Source.HALL_OF_FAME,
                item.kind,
                item.level
            )
        }
    }

    override fun openAchievementList(kind: AchievementKind) {
        val items = when (kind) {
            AchievementKind.LOSCAR_AWARDS -> loscarAwardsItems
            AchievementKind.LORD_OF_TIME -> lordOfTimeItems
            AchievementKind.PRONUNCIATION_GURU -> pronunciationGuruItems
            AchievementKind.SPEAKING_MASTER -> speakingMasterItems
            AchievementKind.STREAKS_POWER -> streakPowerItems
            AchievementKind.UNSPEAKABLE -> return
        }
        presenter.presentAchievementsList(items)
    }

    override fun close() {
        presenter.close()
    }
}
