package com.lolaspeak.lolaspeak.modules.practice;

import android.app.Application;
import android.net.Uri;
import com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity;
import com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor;
import com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking;
import com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenter;
import com.lolaspeak.lolaspeak.modules.practice.router.PracticeRouter;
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

/* compiled from: PracticeConfiguration.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/practice/PracticeConfiguration;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/practice/activity/PracticeActivity;", "getEpisodeId", "", "getUnitId", "(Lcom/lolaspeak/lolaspeak/modules/practice/activity/PracticeActivity;)Ljava/lang/Integer;", "isOscarMode", "", "getUseReadAndSpeakMode", "getImproveEpisodesPronunciation", "getSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PracticeConfiguration {
    public static final PracticeConfiguration INSTANCE = new PracticeConfiguration();

    private PracticeConfiguration() {
    }

    public final void configure(PracticeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        PracticeRouter practiceRouter = new PracticeRouter(new WeakReference(activity));
        PracticePresenter practicePresenter = new PracticePresenter(new WeakReference(activity));
        Recognizer recognizer = new Recognizer(activity, false);
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new PracticeInteractor(practicePresenter, recognizer, new PronunciationService(false), new PracticeNetworking(NetworkApi.INSTANCE.getService()), getEpisodeId(activity), getUnitId(activity), isOscarMode(activity), getUseReadAndSpeakMode(activity), getImproveEpisodesPronunciation(activity), getSource(activity), new RemoteConfigService(), new InternalAnalytics(new WeakReference(activity)), new InternalAnalyticsV2(new WeakReference(activity)), application2.getMixpanelAnalytics(), application2.getLocalStorage(), application2.getProxy()), practiceRouter);
    }

    private final int getEpisodeId(PracticeActivity activity) {
        Uri data = activity.getIntent().getData();
        if (data == null) {
            return activity.getIntent().getIntExtra("EPISODE_ID_EXTRA", 0);
        }
        String lastPathSegment = data.getLastPathSegment();
        if (lastPathSegment != null) {
            return Integer.parseInt(lastPathSegment);
        }
        return -1;
    }

    private final Integer getUnitId(PracticeActivity activity) {
        int intExtra = activity.getIntent().getIntExtra("UNIT_ID_EXTRA", 0);
        if (intExtra == 0) {
            return null;
        }
        return Integer.valueOf(intExtra);
    }

    private final boolean isOscarMode(PracticeActivity activity) {
        return activity.getIntent().getBooleanExtra(PracticeActivity.NON_PAUSE_MODE_EXTRA, false);
    }

    private final boolean getUseReadAndSpeakMode(PracticeActivity activity) {
        return activity.getIntent().getBooleanExtra(PracticeActivity.USE_READ_AND_SPEAK_MODE_EXTRA, false);
    }

    private final boolean getImproveEpisodesPronunciation(PracticeActivity activity) {
        return activity.getIntent().getBooleanExtra("IMPROVE_EPISODES_PRONUNCIATION_EXTRA", true);
    }

    private final Source getSource(PracticeActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA");
        Source source = serializableExtra instanceof Source ? (Source) serializableExtra : null;
        return source == null ? Source.DEEP_LINK : source;
    }
}
