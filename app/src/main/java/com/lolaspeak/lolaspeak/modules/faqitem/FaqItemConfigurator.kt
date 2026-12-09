package com.lolaspeak.lolaspeak.modules.faqitem

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.faqitem.activity.FaqItemActivity
import com.lolaspeak.lolaspeak.modules.faqitem.interactor.FaqItemInteractor
import com.lolaspeak.lolaspeak.modules.faqitem.presenter.FaqItemPresenter
import com.lolaspeak.lolaspeak.modules.faqitem.router.FaqItemRouter
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import java.lang.ref.WeakReference

object FaqItemConfigurator {

    fun configure(activity: FaqItemActivity) {
        val router = FaqItemRouter(WeakReference(activity))
        val presenter = FaqItemPresenter(WeakReference(activity))
        val application = activity.application as Application
        val interactor = FaqItemInteractor(
            presenter,
            application.mixpanelAnalytics,
            InternalAnalyticsV2(WeakReference(activity)),
            getFaqItem(activity)
        )
        activity.configure(interactor, router)
    }

    private fun getFaqItem(activity: FaqItemActivity): FaqItem? {
        return activity.intent.getParcelableExtra(FaqItemActivity.FAQ_ITEM_EXTRA)
    }
}
