package com.lolaspeak.lolaspeak.modules.episodes.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.episodes.networking.EpisodesNetworkingInput
import com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EpisodesInteractor(
    private val networking: EpisodesNetworkingInput,
    private val presenter: EpisodesPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val paywallService: PaywallServiceInput,
    private val courseId: Int
) : EpisodesInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var course: CourseData? = null
    private var hasOscar: Boolean = false
    private var initializationJob: Job? = null

    override fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            course = networking.getCourse(courseId)
            if (course != null) {
                mixpanelAnalytics.SPEAK_EXPERIENCES_EPISODE_LIST(courseId)
                withContext(Dispatchers.Main) {
                    presenter.presentInitialData(course!!)
                    showOscarModal()
                }
            }
        }
    }

    private fun showOscarModal() {
        val episodes = course?.episodes
        val oscarCount = if (episodes != null) {
            episodes.count { episode ->
                (episode.progress?.oscarQuality ?: 0f) >= 80f
            }
        } else {
            0
        }
        val tipsUnlocked = if (episodes != null) {
            episodes.any { episode ->
                val tipsPassed = episode.progress?.tipsPassed ?: 0
                if (tipsPassed > 0) {
                    true
                } else {
                    episode.progress != null && episode.tipsCount == 0
                }
            }
        } else {
            false
        }
        val alreadyShown = if (oscarCount > 0) {
            localStorage.getOscarProgressShown(user.id).also {
                localStorage.setOscarProgressShown(user.id, true)
            }
        } else if (tipsUnlocked) {
            localStorage.getOscarUnlockedShown(user.id).also {
                localStorage.setOscarUnlockedShown(user.id, true)
            }
        } else {
            true
        }
        val episodesCount = course?.episodes?.size ?: 0
        presenter.presentOscarModal(
            tipsUnlocked,
            oscarCount,
            episodesCount,
            hasOscar,
            alreadyShown
        )
    }

    override fun requestCloseActivity() {
        presenter.closeActivity()
    }

    override fun requestOpenEpisodeInfo(position: Int) {
        val episodes = course?.episodes ?: return
        val episode = episodes.getOrNull(position) ?: return
        presenter.presentEpisodeInfo(episode.id)
    }

    override fun requestPaywall(source: Source, episodeName: String) {
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType
        if (paywallType != null && paywallType != PaywallType.NONE) {
            if (paywallType == PaywallType.WINBACK_OFFER) {
                presenter.presentWinbackOffer(source, episodeName)
            } else {
                presenter.presentPaywall(source, episodeName)
            }
        }
    }

    override fun showMoreAboutCourseIfNeeded() {
        if (!localStorage.getMoreAboutCourseShown(user.id, courseId.toString())) {
            localStorage.setMoreAboutCourseShown(user.id, courseId.toString(), true)
            requestMoreAboutCourseActivity()
            launch(Dispatchers.Main) {
                delay(1000L)
                presenter.presentLoaderState(false)
            }
        } else {
            presenter.presentLoaderState(false)
        }
    }

    override fun requestMoreAboutCourseActivity() {
        if (course != null) {
            presenter.presentMoreAboutCourseActivity(course!!)
        }
    }

    override fun requestLoscarAward() {
        if (course != null) {
            val courseTitleImage = course!!.courseTitleImage_190_80 ?: ""
            val shareImage = course!!.shareImage ?: ""
            presenter.presentLoscarAward(
                AchievementItem(
                    kind = AchievementKind.LOSCAR_AWARDS,
                    image = courseTitleImage,
                    shareImage = shareImage,
                    courseId = course!!.id
                )
            )
            mixpanelAnalytics.ACHIEVEMENTS_VIEW_LOSCAR(Source.EPISODE_LIST, course!!.title)
        }
    }
}
