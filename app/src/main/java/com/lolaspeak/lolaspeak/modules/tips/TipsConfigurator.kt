package com.lolaspeak.lolaspeak.modules.tips;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity;
import com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractor;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking;
import com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenter;
import com.lolaspeak.lolaspeak.modules.tips.router.TipsRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.recognizer.Recognizer;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TipsConfigurator.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/tips/TipsConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/tips/activity/TipsActivity;", "getEpisodeID", "", "getTipId", "getUnitId", "(Lcom/lolaspeak/lolaspeak/modules/tips/activity/TipsActivity;)Ljava/lang/Integer;", "getSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "getTipsSource", "Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsSource;", "getTipsData", "Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsData;", "getShowSettings", "", "getShowFavorites", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TipsConfigurator {
    public static final TipsConfigurator INSTANCE = new TipsConfigurator();

    private TipsConfigurator() {
    }

    public final void configure(TipsActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        TipsRouter tipsRouter = new TipsRouter(new WeakReference(activity));
        TipsPresenter tipsPresenter = new TipsPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new TipsInteractor(tipsPresenter, new TipsNetworking(NetworkApi.INSTANCE.getService()), new InternalAnalytics(new WeakReference(activity)), new InternalAnalyticsV2(new WeakReference(activity)), application2.getMixpanelAnalytics(), application2.getLocalStorage(), application2.getProxy(), new Recognizer(activity, true), getTipId(activity), getUnitId(activity), getEpisodeID(activity), getSource(activity), getTipsSource(activity), getTipsData(activity), getShowSettings(activity), getShowFavorites(activity)), tipsRouter);
    }

    private final int getEpisodeID(TipsActivity activity) {
        return activity.getIntent().getIntExtra("EPISODE_ID_EXTRA", 0);
    }

    private final int getTipId(TipsActivity activity) {
        return activity.getIntent().getIntExtra("TIP_ID_EXTRA", 0);
    }

    private final Integer getUnitId(TipsActivity activity) {
        int intExtra = activity.getIntent().getIntExtra("UNIT_ID_EXTRA", 0);
        if (intExtra == 0) {
            return null;
        }
        return Integer.valueOf(intExtra);
    }

    private final Source getSource(TipsActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source");
        return (Source) serializableExtra;
    }

    private final TipsSource getTipsSource(TipsActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra(TipsActivity.TIPS_SOURCE_EXTRA);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.tips.model.TipsSource");
        return (TipsSource) serializableExtra;
    }

    private final TipsData getTipsData(TipsActivity activity) {
        return (TipsData) activity.getIntent().getParcelableExtra(TipsActivity.TIPS_DATA_EXTRA);
    }

    private final boolean getShowSettings(TipsActivity activity) {
        return activity.getIntent().getBooleanExtra(TipsActivity.SHOW_SETTINGS_EXTRA, true);
    }

    private final boolean getShowFavorites(TipsActivity activity) {
        return activity.getIntent().getBooleanExtra(TipsActivity.SHOW_FAVORITES_EXTRA, true);
    }
}
