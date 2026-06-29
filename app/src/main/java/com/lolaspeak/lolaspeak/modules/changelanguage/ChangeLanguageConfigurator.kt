package com.lolaspeak.lolaspeak.modules.changelanguage;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivity;
import com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractor;
import com.lolaspeak.lolaspeak.modules.changelanguage.presenter.ChangeLanguagePresenter;
import com.lolaspeak.lolaspeak.modules.changelanguage.router.ChangeLanguageRouter;
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChangeLanguageConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/changelanguage/ChangeLanguageConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/changelanguage/activity/ChangeLanguageActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChangeLanguageConfigurator {
    public static final ChangeLanguageConfigurator INSTANCE = new ChangeLanguageConfigurator();

    private ChangeLanguageConfigurator() {
    }

    public final void configure(ChangeLanguageActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ChangeLanguageRouter changeLanguageRouter = new ChangeLanguageRouter(new WeakReference(activity));
        ChangeLanguagePresenter changeLanguagePresenter = new ChangeLanguagePresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new ChangeLanguageInteractor(changeLanguagePresenter, new LanguagesNetworking(NetworkApi.INSTANCE.getService()), application2.getMixpanelAnalytics(), application2.getLocalStorage()), changeLanguageRouter);
    }
}
