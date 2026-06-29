package com.lolaspeak.lolaspeak.modules.contentfilter;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterActivity;
import com.lolaspeak.lolaspeak.modules.contentfilter.interactor.ContentFilterInteractor;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest;
import com.lolaspeak.lolaspeak.modules.contentfilter.presenter.ContentFilterPresenter;
import com.lolaspeak.lolaspeak.modules.contentfilter.router.ContentFilterRouter;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContentFilterConfigurator.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/contentfilter/ContentFilterConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/activity/ContentFilterActivity;", "getContentFilterRequest", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterRequest;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ContentFilterConfigurator {
    public static final ContentFilterConfigurator INSTANCE = new ContentFilterConfigurator();

    private ContentFilterConfigurator() {
    }

    public final void configure(ContentFilterActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ContentFilterRouter contentFilterRouter = new ContentFilterRouter(new WeakReference(activity));
        ContentFilterPresenter contentFilterPresenter = new ContentFilterPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new ContentFilterInteractor(contentFilterPresenter, ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), getContentFilterRequest(activity)), contentFilterRouter);
    }

    private final ContentFilterRequest getContentFilterRequest(ContentFilterActivity activity) {
        return (ContentFilterRequest) activity.getIntent().getParcelableExtra(ContentFilterActivity.CONTENT_FILTER_REQUEST_EXTRA);
    }
}
