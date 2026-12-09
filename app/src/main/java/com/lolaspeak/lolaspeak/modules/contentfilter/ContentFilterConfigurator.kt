package com.lolaspeak.lolaspeak.modules.contentfilter

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterActivity
import com.lolaspeak.lolaspeak.modules.contentfilter.interactor.ContentFilterInteractor
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.contentfilter.presenter.ContentFilterPresenter
import com.lolaspeak.lolaspeak.modules.contentfilter.router.ContentFilterRouter
import java.lang.ref.WeakReference

object ContentFilterConfigurator {

    fun configure(activity: ContentFilterActivity) {
        val router = ContentFilterRouter(WeakReference(activity))
        val presenter = ContentFilterPresenter(WeakReference(activity))
        val application = activity.application as Application
        val interactor = ContentFilterInteractor(
            presenter,
            application.mixpanelAnalytics,
            getContentFilterRequest(activity)
        )
        activity.configure(interactor, router)
    }

    private fun getContentFilterRequest(activity: ContentFilterActivity): ContentFilterRequest? {
        return activity.intent.getParcelableExtra(ContentFilterActivity.CONTENT_FILTER_REQUEST_EXTRA)
    }
}
