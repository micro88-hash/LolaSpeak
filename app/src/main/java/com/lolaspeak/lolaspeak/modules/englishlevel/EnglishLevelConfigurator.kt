package com.lolaspeak.lolaspeak.modules.englishlevel

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity
import com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking
import com.lolaspeak.lolaspeak.modules.englishlevel.presenter.EnglishLevelPresenter
import com.lolaspeak.lolaspeak.modules.englishlevel.router.EnglishLevelRouter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import java.lang.ref.WeakReference

object EnglishLevelConfigurator {

    fun configure(activity: EnglishLevelActivity) {
        val englishLevelRouter = EnglishLevelRouter(WeakReference(activity))
        val englishLevelPresenter = EnglishLevelPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            EnglishLevelInteractor(
                englishLevelPresenter,
                EnglishLevelNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
                InternalAnalyticsV2(WeakReference(activity)),
                getCurrentEnglishLevel(activity)
            ),
            englishLevelRouter
        )
    }

    private fun getCurrentEnglishLevel(activity: EnglishLevelActivity): EnglishLevel? {
        val serializableExtra =
            activity.intent.getSerializableExtra(EnglishLevelActivity.CURRENT_ENGLISH_LEVEL_EXTRA)
        return if (serializableExtra is EnglishLevel) {
            serializableExtra
        } else {
            null
        }
    }
}
