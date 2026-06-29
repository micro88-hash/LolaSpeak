package com.lolaspeak.lolaspeak.modules.contentfilter

import android.app.Application
import com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterActivity
import com.lolaspeak.lolaspeak.modules.contentfilter.interactor.ContentFilterInteractor
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.contentfilter.presenter.ContentFilterPresenter
import com.lolaspeak.lolaspeak.modules.contentfilter.router.ContentFilterRouter
import java.lang.ref.WeakReference
object ContentFilterConfigurator {
    private var xi: ,
    private var contentFilterRouter: ContentFilterRouter
    private var contentFilterPresenter: ContentFilterPresenter
    private var application: Application
    fun getContentFilterRequest(activity: ContentFilterActivity): ContentFilterRequest {
        return (ContentFilterRequest) activity.getIntent().getParcelableExtra(ContentFilterActivity.CONTENT_FILTER_REQUEST_EXTRA)
    }
}
