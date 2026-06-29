package com.lolaspeak.lolaspeak.modules.giftactivation;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity;
import com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor;
import com.lolaspeak.lolaspeak.modules.giftactivation.networking.GiftActivationNetworking;
import com.lolaspeak.lolaspeak.modules.giftactivation.presenter.GiftActivationPresenter;
import com.lolaspeak.lolaspeak.modules.giftactivation.router.GiftActivationRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GiftActivationConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftactivation/GiftActivationConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/giftactivation/activity/GiftActivationActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GiftActivationConfigurator {
    public static final GiftActivationConfigurator INSTANCE = new GiftActivationConfigurator();

    private GiftActivationConfigurator() {
    }

    public final void configure(GiftActivationActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GiftActivationRouter giftActivationRouter = new GiftActivationRouter(new WeakReference(activity));
        GiftActivationPresenter giftActivationPresenter = new GiftActivationPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new GiftActivationInteractor(giftActivationPresenter, new GiftActivationNetworking(NetworkApi.INSTANCE.getService()), new RemoteConfigService(), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics()), giftActivationRouter);
    }
}
