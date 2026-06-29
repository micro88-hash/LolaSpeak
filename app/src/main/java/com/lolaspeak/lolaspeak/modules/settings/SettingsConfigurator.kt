package com.lolaspeak.lolaspeak.modules.settings;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking;
import com.lolaspeak.lolaspeak.modules.familyplanlist.networking.FamilyPlanListNetworking;
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking.GiftPurchaseListNetworking;
import com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking;
import com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity;
import com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor;
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType;
import com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking;
import com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenter;
import com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsConfigurator.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/SettingsConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/settings/activity/SettingsActivity;", "getMenuType", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsMenuType;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SettingsConfigurator {
    public static final SettingsConfigurator INSTANCE = new SettingsConfigurator();

    private SettingsConfigurator() {
    }

    public final void configure(SettingsActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SettingsPresenter settingsPresenter = new SettingsPresenter(new WeakReference(activity));
        SettingsRouter settingsRouter = new SettingsRouter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new SettingsInteractor(settingsPresenter, new SettingsNetworking(NetworkApi.INSTANCE.getService()), new EnglishLevelNetworking(NetworkApi.INSTANCE.getService()), new GiftPurchaseListNetworking(NetworkApi.INSTANCE.getService()), new JourneyNetworking(NetworkApi.INSTANCE.getService()), new FamilyPlanListNetworking(NetworkApi.INSTANCE.getService()), new InternalAnalytics(new WeakReference(activity)), new InternalAnalyticsV2(new WeakReference(activity)), application2.getMixpanelAnalytics(), new PaywallService(NetworkApi.INSTANCE.getService()), application2.getLocalStorage(), new RemoteConfigService(), getMenuType(activity)), settingsRouter);
    }

    private final SettingsMenuType getMenuType(SettingsActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra(SettingsActivity.MENU_TYPE_EXTRA);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType");
        return (SettingsMenuType) serializableExtra;
    }
}
