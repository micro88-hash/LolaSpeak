package com.lolaspeak.lolaspeak.modules.faqlist;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivity;
import com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractor;
import com.lolaspeak.lolaspeak.modules.faqlist.networking.FaqListNetworking;
import com.lolaspeak.lolaspeak.modules.faqlist.presenter.FaqListPresenter;
import com.lolaspeak.lolaspeak.modules.faqlist.router.FaqListRouter;
import com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaqListConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/faqlist/FaqListConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/faqlist/activity/FaqListActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FaqListConfigurator {
    public static final FaqListConfigurator INSTANCE = new FaqListConfigurator();

    private FaqListConfigurator() {
    }

    public final void configure(FaqListActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FaqListRouter faqListRouter = new FaqListRouter(new WeakReference(activity));
        FaqListPresenter faqListPresenter = new FaqListPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new FaqListInteractor(faqListPresenter, new FaqListNetworking(NetworkApi.INSTANCE.getService()), new FeedbackNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), new InternalAnalyticsV2(new WeakReference(activity))), faqListRouter);
    }
}
