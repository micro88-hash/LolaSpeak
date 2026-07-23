package com.lolaspeak.lolaspeak.modules.faqlist

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivity
import com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor
import com.lolaspeak.lolaspeak.modules.faqlist.networking.FaqListNetworking
import com.lolaspeak.lolaspeak.modules.faqlist.presenter.FaqListPresenter
import com.lolaspeak.lolaspeak.modules.faqlist.router.FaqListRouter
import com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import java.lang.ref.WeakReference

object FaqListConfigurator {

    fun configure(activity: FaqListActivity) {
        val faqListRouter = FaqListRouter(WeakReference(activity))
        val faqListPresenter = FaqListPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            FaqListInteractor(
                faqListPresenter,
                FaqListNetworking(NetworkApi.INSTANCE.service),
                FeedbackNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
                InternalAnalyticsV2(WeakReference(activity))
            ),
            faqListRouter
        )
    }
}
