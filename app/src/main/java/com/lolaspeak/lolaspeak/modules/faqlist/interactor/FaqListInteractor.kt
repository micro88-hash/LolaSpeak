package com.lolaspeak.lolaspeak.modules.faqlist.interactor;

import android.os.Build;
import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.modules.faqlist.networking.FaqListNetworkingInput;
import com.lolaspeak.lolaspeak.modules.faqlist.presenter.FaqListPresenterInput;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem;
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: FaqListInteractor.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00020\u001aX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/faqlist/interactor/FaqListInteractor;", "Lcom/lolaspeak/lolaspeak/modules/faqlist/interactor/FaqListInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/faqlist/presenter/FaqListPresenterInput;", "faqListNetworking", "Lcom/lolaspeak/lolaspeak/modules/faqlist/networking/FaqListNetworkingInput;", "feedbackNetworking", "Lcom/lolaspeak/lolaspeak/modules/feedback/networking/FeedbackNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/faqlist/presenter/FaqListPresenterInput;Lcom/lolaspeak/lolaspeak/modules/faqlist/networking/FaqListNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/feedback/networking/FeedbackNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;)V", "initialize", "", "close", "requestFaqItem", "item", "Lcom/lolaspeak/lolaspeak/networking/model/faq/FaqItem;", "questionTextChanged", "text", "", "sendQuestion", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FaqListInteractor implements FaqListInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final FaqListNetworkingInput faqListNetworking;
    private final FeedbackNetworkingInput feedbackNetworking;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final FaqListPresenterInput presenter;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public FaqListInteractor(FaqListPresenterInput presenter, FaqListNetworkingInput faqListNetworking, FeedbackNetworkingInput feedbackNetworking, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsV2Input internalAnalyticsV2) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(faqListNetworking, "faqListNetworking");
        Intrinsics.checkNotNullParameter(feedbackNetworking, "feedbackNetworking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.faqListNetworking = faqListNetworking;
        this.feedbackNetworking = feedbackNetworking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractorInput
    public void initialize() {
        this.mixpanelAnalytics.FAQ_VIEW();
        BuildersKt.launch(this, Dispatchers.getIO(), null, new FaqListInteractor$initialize$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractorInput
    public void close() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractorInput
    public void requestFaqItem(FaqItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.presenter.presentFaqItem(item);
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractorInput
    public void questionTextChanged(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.presenter.presentSendButtonState(StringsKt.trim((CharSequence) text).toString().length() > 0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractorInput
    public void sendQuestion(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.mixpanelAnalytics.FAQ_QUESTION();
        String str = Build.MANUFACTURER + " " + Build.MODEL;
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        BuildersKt.launch(this, Dispatchers.getIO(), null, new FaqListInteractor$sendQuestion$1(this, new IssueRequestData(IssueReportSource.FAQ.toString(), text, RELEASE, BuildConfig.VERSION_NAME, "Lola Speak", str, -1, null, null, null, null, null, null, 8064, null), null), 2, null);
        this.presenter.presentGratitudeBanner();
    }
}
