package com.lolaspeak.lolaspeak.modules.episodeinfo.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworkingInput
import com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EpisodeInfoInteractor(
    private val presenter: EpisodeInfoPresenterInput,
    private val episodeInfoNetworking: EpisodeInfoNetworkingInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val episodeId: Int,
    private var source: Source
) : EpisodeInfoInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var episode: EpisodeInfoData? = null
    private var initializationJob: Job? = null

    override fun onResume() {
        initialize()
        checkXpChange()
        checkNewAchievements()
        checkUserFeedbackNeeded()
    }

    private fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val episodeData = episodeInfoNetworking.getEpisodeInfo(episodeId)
            if (episodeData == null) {
                requestCloseActivity()
                return@launch
            }
            episode = episodeData
            mixpanelAnalytics.EPISODE_INFO_OPENED(
                episode!!.courseTitle,
                episode!!.name,
                source
            )
            withContext(Dispatchers.Main) {
                presenter.presentButtons(episode!!)
            }
        }
    }

    override fun requestCloseActivity() {
        presenter.closeActivity()
    }

    override fun onPracticeRequested() {
        val practiceSource = if (source == Source.FEED_NEXT_EPISODE_BUTTON) {
            Source.FEED_NEXT_EPISODE_BUTTON
        } else {
            Source.EPISODE_INFO
        }
        presenter.presentPractice(episode!!.id, practiceSource)
    }

    override fun onOscarRequested() {
        val episodeData = episode
        if (episodeData != null) {
            presenter.presentOscar(episodeData.id)
        }
    }

    override fun onTipsRequested() {
        val episodeData = episode
        if (episodeData != null) {
            presenter.presentTips(episodeData.id)
        }
    }

    override fun onPronunciationRequested() {
        val episodeData = episode
        if (episodeData != null) {
            presenter.presentPronunciation(episodeData.id)
        }
    }

    override fun onRecordingRequested() {
        val episodeData = episode
        if (episodeData != null) {
            presenter.presentReview(episodeData)
        }
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    private fun checkNewAchievements() {
        launch(Dispatchers.IO) {
            val achievementsProgress = profileNetworking.getAchievementsProgress() ?: return@launch
            val earnedAwards = achievementsProgress.completed.map { AchievementItem(it) }
            withContext(Dispatchers.Main) {
                val currentStreak = achievementsProgress.currentStreak
                if (currentStreak != null) {
                    presenter.presentStreakDayCompleted(currentStreak)
                }
                for (award in earnedAwards) {
                    presenter.presentAchievement(award)
                    mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                        Source.EPISODE_INFO,
                        award.kind,
                        award.level
                    )
                }
            }
        }
    }

    private fun checkUserFeedbackNeeded() {
        val episodeData = episode
        if (episodeData != null) {
            if (!localStorage.getCourseUserFeedbackShown(user.id, episodeData.courseId.toString())) {
                launch(Dispatchers.IO) {
                    val courseCompletedInfo =
                        episodeInfoNetworking.checkCourseIsCompleted(episode!!.courseId)
                    if (courseCompletedInfo != null && courseCompletedInfo.coursePassed) {
                        localStorage.setCourseUserFeedbackShown(
                            user.id,
                            episode!!.courseId.toString(),
                            true
                        )
                        withContext(Dispatchers.Main) {
                            presenter.presentFeedbackModal(
                                FeedbackDialogKind.FEEDBACK_COURSE,
                                episode!!.id,
                                episode!!.courseId
                            )
                        }
                    }
                }
            }
        }
    }

    companion object {
        const val TAG = "EpisodeInfoInteractor"
    }
}
