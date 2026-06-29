package com.lolaspeak.lolaspeak.modules.languages;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity;
import com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractor;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking;
import com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenter;
import com.lolaspeak.lolaspeak.modules.languages.router.LanguagesRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LanguagesConfigurator.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languages/LanguagesConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/languages/activity/LanguagesActivity;", "getScreenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "getShowSkip", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguagesConfigurator {
    public static final LanguagesConfigurator INSTANCE = new LanguagesConfigurator();

    private LanguagesConfigurator() {
    }

    public final void configure(LanguagesActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LanguagesRouter languagesRouter = new LanguagesRouter(new WeakReference(activity));
        LanguagesPresenter languagesPresenter = new LanguagesPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new LanguagesInteractor(languagesPresenter, new LanguagesNetworking(NetworkApi.INSTANCE.getService()), new InternalAnalytics(new WeakReference(activity)), new InternalAnalyticsV2(new WeakReference(activity)), application2.getMixpanelAnalytics(), application2.getLocalStorage(), getScreenType(activity), getShowSkip(activity)), languagesRouter);
    }

    private final LanguagesScreenType getScreenType(LanguagesActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra(LanguagesActivity.SCREEN_TYPE_EXTRA);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType");
        return (LanguagesScreenType) serializableExtra;
    }

    private final boolean getShowSkip(LanguagesActivity activity) {
        return activity.getIntent().getBooleanExtra(LanguagesActivity.SHOW_SKIP_EXTRA, false);
    }
}
