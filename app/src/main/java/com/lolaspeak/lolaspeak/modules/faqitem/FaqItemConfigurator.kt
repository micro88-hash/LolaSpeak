package com.lolaspeak.lolaspeak.modules.faqitem

import android.app.Application
import com.lolaspeak.lolaspeak.modules.faqitem.activity.FaqItemActivity
import com.lolaspeak.lolaspeak.modules.faqitem.interactor.FaqItemInteractor
import com.lolaspeak.lolaspeak.modules.faqitem.presenter.FaqItemPresenter
import com.lolaspeak.lolaspeak.modules.faqitem.router.FaqItemRouter
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import java.lang.ref.WeakReference
object FaqItemConfigurator {
    private var xi: ,
    private var faqItemRouter: FaqItemRouter
    private var faqItemPresenter: FaqItemPresenter
    private var application: Application
    fun getFaqItem(activity: FaqItemActivity): FaqItem {
        return (FaqItem) activity.getIntent().getParcelableExtra(FaqItemActivity.FAQ_ITEM_EXTRA)
    }
}
