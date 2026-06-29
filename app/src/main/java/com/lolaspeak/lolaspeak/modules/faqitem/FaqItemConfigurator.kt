package com.lolaspeak.lolaspeak.modules.faqitem;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.faqitem.activity.FaqItemActivity;
import com.lolaspeak.lolaspeak.modules.faqitem.interactor.FaqItemInteractor;
import com.lolaspeak.lolaspeak.modules.faqitem.presenter.FaqItemPresenter;
import com.lolaspeak.lolaspeak.modules.faqitem.router.FaqItemRouter;
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaqItemConfigurator.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/faqitem/FaqItemConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/faqitem/activity/FaqItemActivity;", "getFaqItem", "Lcom/lolaspeak/lolaspeak/networking/model/faq/FaqItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FaqItemConfigurator {
    public static final FaqItemConfigurator INSTANCE = new FaqItemConfigurator();

    private FaqItemConfigurator() {
    }

    public final void configure(FaqItemActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FaqItemRouter faqItemRouter = new FaqItemRouter(new WeakReference(activity));
        FaqItemPresenter faqItemPresenter = new FaqItemPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new FaqItemInteractor(faqItemPresenter, ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), new InternalAnalyticsV2(new WeakReference(activity)), getFaqItem(activity)), faqItemRouter);
    }

    private final FaqItem getFaqItem(FaqItemActivity activity) {
        return (FaqItem) activity.getIntent().getParcelableExtra(FaqItemActivity.FAQ_ITEM_EXTRA);
    }
}
