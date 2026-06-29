package com.lolaspeak.lolaspeak.modules.journeysettings;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity;
import com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractor;
import com.lolaspeak.lolaspeak.modules.journeysettings.networking.JourneySettingsNetworking;
import com.lolaspeak.lolaspeak.modules.journeysettings.presenter.JourneySettingsPresenter;
import com.lolaspeak.lolaspeak.modules.journeysettings.router.JourneySettingsRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneySettingsConfigurator.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysettings/JourneySettingsConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/journeysettings/activity/JourneySettingsActivity;", "getSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneySettingsConfigurator {
    public static final JourneySettingsConfigurator INSTANCE = new JourneySettingsConfigurator();

    private JourneySettingsConfigurator() {
    }

    public final void configure(JourneySettingsActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        JourneySettingsRouter journeySettingsRouter = new JourneySettingsRouter(new WeakReference(activity));
        JourneySettingsPresenter journeySettingsPresenter = new JourneySettingsPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new JourneySettingsInteractor(journeySettingsPresenter, new JourneySettingsNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), new InternalAnalyticsV2(new WeakReference(activity)), getSource(activity)), journeySettingsRouter);
    }

    private final Source getSource(JourneySettingsActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source");
        return (Source) serializableExtra;
    }
}
