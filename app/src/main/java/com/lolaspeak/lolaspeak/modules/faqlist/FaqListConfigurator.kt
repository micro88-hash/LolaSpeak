package com.lolaspeak.lolaspeak.modules.faqlist

import android.app.Application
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
    private var xi: ,
    private var faqListRouter: FaqListRouter
    private var faqListPresenter: FaqListPresenter
    private var application: Application
}
