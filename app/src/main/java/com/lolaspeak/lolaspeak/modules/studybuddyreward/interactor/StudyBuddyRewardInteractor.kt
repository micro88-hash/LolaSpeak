package com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor

import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem
import com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlin.math.roundToInt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class StudyBuddyRewardInteractor(
    private val presenter: StudyBuddyRewardPresenterInput,
    private val resultItems: List<StudyBuddyResultItem>,
    private val studyBuddyNetworking: StudyBuddyNetworkingInput,
    private val paywallService: PaywallServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput
) : StudyBuddyRewardInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var groups: List<StudyBuddyResultGroup> = emptyList()

    override fun initialize() {
        mixpanelAnalytics.BUDDY_VIEW_RESULTS()
        if (resultItems.isNotEmpty()) {
            val correctCount = resultItems.count { it.isCorrect }
            val score = ((correctCount.toFloat() / resultItems.size) * 100).roundToInt()
            groups = resultItems
                .groupBy { it.isCorrect }
                .map { (isCorrect, items) -> StudyBuddyResultGroup(items, isCorrect) }
                .sortedByDescending { it.isCorrect }
            groups.lastOrNull()?.isExpanded = true
            presenter.presentScore(score)
            presenter.presentResultGroups(groups)
        } else {
            presenter.presentScore(0)
        }
        if (!localStorage.getStudyBuddyFeedbackShown(user.id)) {
            localStorage.setStudyBuddyFeedbackShown(user.id, true)
            presenter.presentFeedbackModal()
        }
    }

    override fun requestClose() {
        mixpanelAnalytics.BUDDY_CLOSE()
        presenter.close()
    }

    override fun requestNextPractice() {
        launch(Dispatchers.IO) {
            val response = studyBuddyNetworking.getStudyBuddyIsAvailable()
            withContext(Dispatchers.Main) {
                if (response != null && !response.available) {
                    showPaywall()
                } else {
                    mixpanelAnalytics.BUDDY_NEXT_PRACTICE()
                    presenter.presentNextPracticeResult()
                    presenter.close()
                }
            }
        }
    }

    override fun requestTryAgain() {
        launch(Dispatchers.IO) {
            val response = studyBuddyNetworking.getStudyBuddyIsAvailable()
            withContext(Dispatchers.Main) {
                if (response != null && !response.available) {
                    showPaywall()
                } else {
                    mixpanelAnalytics.BUDDY_START_OVER()
                    presenter.presentTryAgainResult()
                    presenter.close()
                }
            }
        }
    }

    private fun showPaywall() {
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType
        if (paywallType != null) {
            if (paywallType != PaywallType.NONE) {
                if (paywallType == PaywallType.WINBACK_OFFER) {
                    presenter.presentWinbackOffer()
                    return
                }
                presenter.presentPaywall()
            }
        }
    }

    override fun notifyProgressAnimationEnd(x: Double, y: Double) {
        presenter.stopProgressAudio()
        presenter.presentProgressCompletedAudio()
    }

    override fun reportIssue() {
        presenter.presentIssueReportModal()
    }
}
