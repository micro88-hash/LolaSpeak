package com.lolaspeak.lolaspeak.modules.freespeakingcategory

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivity
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.interactor.FreeSpeakingCategoryInteractor
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking.FreeSpeakingCategoryNetworking
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter.FreeSpeakingCategoryPresenter
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.router.FreeSpeakingCategoryRouter
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object FreeSpeakingCategoryConfigurator {

    fun configure(activity: FreeSpeakingCategoryActivity) {
        val freeSpeakingCategoryRouter = FreeSpeakingCategoryRouter(WeakReference(activity))
        val freeSpeakingCategoryPresenter = FreeSpeakingCategoryPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            FreeSpeakingCategoryInteractor(
                freeSpeakingCategoryPresenter,
                FreeSpeakingCategoryNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
                application.localStorage,
                PaywallService(NetworkApi.INSTANCE.service),
                LeaderboardMyXpService(
                    WeakReference(activity),
                    LeaderboardNetworking(NetworkApi.INSTANCE.service)
                ),
                getCategoryId(activity),
                getCategoryName(activity),
                getCategoryImage(activity),
                getIsMyTopicsExtra(activity)
            ),
            freeSpeakingCategoryRouter
        )
    }

    private fun getCategoryId(activity: FreeSpeakingCategoryActivity): Int {
        return activity.intent.getIntExtra(FreeSpeakingCategoryActivity.CATEGORY_ID_EXTRA, 0)
    }

    private fun getCategoryName(activity: FreeSpeakingCategoryActivity): String {
        return activity.intent.getStringExtra(FreeSpeakingCategoryActivity.CATEGORY_NAME_EXTRA) ?: ""
    }

    private fun getCategoryImage(activity: FreeSpeakingCategoryActivity): String {
        return activity.intent.getStringExtra(FreeSpeakingCategoryActivity.CATEGORY_IMAGE_EXTRA) ?: ""
    }

    private fun getIsMyTopicsExtra(activity: FreeSpeakingCategoryActivity): Boolean {
        return activity.intent.getBooleanExtra(FreeSpeakingCategoryActivity.IS_MY_TOPICS_EXTRA, false)
    }
}
