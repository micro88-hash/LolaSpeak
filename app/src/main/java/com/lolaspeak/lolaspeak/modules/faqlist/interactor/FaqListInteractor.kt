package com.lolaspeak.lolaspeak.modules.faqlist.interactor

import android.os.Build
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.faqlist.networking.FaqListNetworkingInput
import com.lolaspeak.lolaspeak.modules.faqlist.presenter.FaqListPresenterInput
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class FaqListInteractor : FaqListInteractorInput, CoroutineScope {
    private var xi: ,
    private val faqListNetworking: FaqListNetworkingInput
    private val feedbackNetworking: FeedbackNetworkingInput
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: FaqListPresenterInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun FaqListInteractor(presenter: FaqListPresenterInput, faqListNetworking: FaqListNetworkingInput, feedbackNetworking: FeedbackNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput, internalAnalyticsV2: InternalAnalyticsV2Input): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        faqListNetworking = faqListNetworking
        feedbackNetworking = feedbackNetworking
        mixpanelAnalytics = mixpanelAnalytics
        internalAnalyticsV2 = internalAnalyticsV2
    }
    fun initialize(): Unit {
        mixpanelAnalytics.FAQ_VIEW()
        launch(this, Dispatchers.getIO(), null, FaqListInteractor$initialize$1(this, null), 2, null)
    }
    fun close(): Unit {
        presenter.close()
    }
    fun requestFaqItem(item: FaqItem): Unit {
        presenter.presentFaqItem(item)
    }
    fun questionTextChanged(text: String): Unit {
        presenter.presentSendButtonState(trim((CharSequence) text).toString().length() > 0)
    }
    fun sendQuestion(text: String): Unit {
        mixpanelAnalytics.FAQ_QUESTION()
        val str: String = Build.MANUFACTURER + " " + Build.MODEL
        val RELEASE: String = Build.VERSION.RELEASE
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE")
        launch(this, Dispatchers.getIO(), null, FaqListInteractor$sendQuestion$1(this, IssueRequestData(IssueReportSource.FAQ.toString(), text, RELEASE, BuildConfig.VERSION_NAME, "Lola Speak", str, -1, null, null, null, null, null, null, 8064, null), null), 2, null)
        presenter.presentGratitudeBanner()
    }
}
