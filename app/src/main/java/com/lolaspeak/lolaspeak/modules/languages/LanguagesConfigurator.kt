package com.lolaspeak.lolaspeak.modules.languages

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking
import com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenter
import com.lolaspeak.lolaspeak.modules.languages.router.LanguagesRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import java.lang.ref.WeakReference

object LanguagesConfigurator {
    fun configure(activity: LanguagesActivity) {
        val languagesRouter = LanguagesRouter(WeakReference(activity))
        val languagesPresenter = LanguagesPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            LanguagesInteractor(
                languagesPresenter,
                LanguagesNetworking(NetworkApi.INSTANCE.service),
                InternalAnalytics(WeakReference(activity)),
                InternalAnalyticsV2(WeakReference(activity)),
                application.mixpanelAnalytics,
                application.localStorage,
                getScreenType(activity),
                getShowSkip(activity)
            ),
            languagesRouter
        )
    }

    private fun getScreenType(activity: LanguagesActivity): LanguagesScreenType {
        return activity.intent.getSerializableExtra(LanguagesActivity.SCREEN_TYPE_EXTRA) as LanguagesScreenType
    }

    private fun getShowSkip(activity: LanguagesActivity): Boolean {
        return activity.intent.getBooleanExtra(LanguagesActivity.SHOW_SKIP_EXTRA, false)
    }
}
