package com.lolaspeak.lolaspeak.modules.appiconselector;

import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragment;
import com.lolaspeak.lolaspeak.modules.appiconselector.interactor.AppIconSelectorInteractor;
import com.lolaspeak.lolaspeak.modules.appiconselector.presenter.AppIconSelectorPresenter;
import com.lolaspeak.lolaspeak.modules.appiconselector.router.AppIconSelectorRouter;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppIconSelectorConfigurator.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/appiconselector/AppIconSelectorConfigurator;", "", "<init>", "()V", "configure", "", "fragment", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/fragment/AppIconSelectorFragment;", "getLastAvailableIconNumber", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppIconSelectorConfigurator {
    public static final AppIconSelectorConfigurator INSTANCE = new AppIconSelectorConfigurator();

    private AppIconSelectorConfigurator() {
    }

    public final void configure(AppIconSelectorFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        AppIconSelectorRouter appIconSelectorRouter = new AppIconSelectorRouter(new WeakReference(fragment));
        AppIconSelectorPresenter appIconSelectorPresenter = new AppIconSelectorPresenter(new WeakReference(fragment));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        fragment.configure(new AppIconSelectorInteractor(appIconSelectorPresenter, application2.getLocalStorage(), getLastAvailableIconNumber(fragment), application2.getMixpanelAnalytics()), appIconSelectorRouter);
    }

    private final int getLastAvailableIconNumber(AppIconSelectorFragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            return arguments.getInt(AppIconSelectorFragment.LAST_AVAILABLE_ICON_NUMBER_PARAM);
        }
        return -1;
    }
}
