package com.lolaspeak.lolaspeak.modules.studybuddyreward

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking
import com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity
import com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor.StudyBuddyRewardInteractor
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem
import com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenter
import com.lolaspeak.lolaspeak.modules.studybuddyreward.router.StudyBuddyRewardRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object StudyBuddyRewardConfigurator {
    fun configure(activity: StudyBuddyRewardActivity) {
        val studyBuddyRewardRouter = StudyBuddyRewardRouter(WeakReference(activity))
        val studyBuddyRewardPresenter = StudyBuddyRewardPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            StudyBuddyRewardInteractor(
                studyBuddyRewardPresenter,
                getResultItems(activity),
                StudyBuddyNetworking(NetworkApi.INSTANCE.service),
                PaywallService(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
                application.localStorage
            ),
            studyBuddyRewardRouter
        )
    }

    private fun getResultItems(activity: StudyBuddyRewardActivity): List<StudyBuddyResultItem> {
        return activity.intent.getParcelableArrayListExtra(StudyBuddyRewardActivity.RESULT_ITEMS_EXTRA)
            ?: emptyList()
    }
}
