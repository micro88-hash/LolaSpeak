package com.lolaspeak.lolaspeak.modules.pronunciation;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity;
import com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractor;
import com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking;
import com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenter;
import com.lolaspeak.lolaspeak.modules.pronunciation.router.PronunciationRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationService;
import com.lolaspeak.lolaspeak.services.recognizer.Recognizer;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationConfigurator.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciation/PronunciationConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/activity/PronunciationActivity;", "getPackId", "", "getEpisodeId", "getUnitId", "(Lcom/lolaspeak/lolaspeak/modules/pronunciation/activity/PronunciationActivity;)Ljava/lang/Integer;", "getIsAiContent", "", "getSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationConfigurator {
    public static final PronunciationConfigurator INSTANCE = new PronunciationConfigurator();

    private PronunciationConfigurator() {
    }

    public final void configure(PronunciationActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        PronunciationRouter pronunciationRouter = new PronunciationRouter(new WeakReference(activity));
        PronunciationPresenter pronunciationPresenter = new PronunciationPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new PronunciationInteractor(pronunciationPresenter, new InternalAnalytics(new WeakReference(activity)), new InternalAnalyticsV2(new WeakReference(activity)), application2.getMixpanelAnalytics(), getEpisodeId(activity), getPackId(activity), getUnitId(activity), getIsAiContent(activity), new Recognizer(activity, true), new PronunciationService(application2.getLocalStorage().getIsBeginnerModel()), new PronunciationNetworking(NetworkApi.INSTANCE.getService()), new RemoteConfigService(), application2.getLocalStorage(), application2.getProxy(), getSource(activity)), pronunciationRouter);
    }

    private final int getPackId(PronunciationActivity activity) {
        return activity.getIntent().getIntExtra("PACK_ID_EXTRA", 0);
    }

    private final int getEpisodeId(PronunciationActivity activity) {
        return activity.getIntent().getIntExtra("EPISODE_ID_EXTRA", 0);
    }

    private final Integer getUnitId(PronunciationActivity activity) {
        int intExtra = activity.getIntent().getIntExtra("UNIT_ID_EXTRA", 0);
        if (intExtra == 0) {
            return null;
        }
        return Integer.valueOf(intExtra);
    }

    private final boolean getIsAiContent(PronunciationActivity activity) {
        return activity.getIntent().getBooleanExtra("IS_AI_CONTENT_EXTRA", false);
    }

    private final Source getSource(PronunciationActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source");
        return (Source) serializableExtra;
    }
}
