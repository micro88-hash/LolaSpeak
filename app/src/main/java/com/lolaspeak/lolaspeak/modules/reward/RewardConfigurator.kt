package com.lolaspeak.lolaspeak.modules.reward;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity;
import com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractor;
import com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenter;
import com.lolaspeak.lolaspeak.modules.reward.router.RewardRouter;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RewardConfigurator.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/reward/RewardConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/reward/activity/RewardActivity;", "getQuality", "", "getPronunciationScore", "getSmoothness", "getIntonation", "getFinishedEpisodesCount", "getEpisodesCount", "getIsOscarMode", "", "getImproveEpisodesPronunciation", "getEpisodeId", "getEpisodeName", "", "getCourseTitle", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RewardConfigurator {
    public static final RewardConfigurator INSTANCE = new RewardConfigurator();

    private RewardConfigurator() {
    }

    public final void configure(RewardActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        RewardRouter rewardRouter = new RewardRouter(new WeakReference(activity));
        RewardPresenter rewardPresenter = new RewardPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new RewardInteractor(rewardPresenter, application2.getMixpanelAnalytics(), getQuality(activity), getPronunciationScore(activity), getSmoothness(activity), getIntonation(activity), getEpisodesCount(activity), getFinishedEpisodesCount(activity), getIsOscarMode(activity), getImproveEpisodesPronunciation(activity), getEpisodeId(activity), getEpisodeName(activity), getCourseTitle(activity), application2.getProxy()), rewardRouter);
    }

    private final int getQuality(RewardActivity activity) {
        return activity.getIntent().getIntExtra("QUALITY_EXTRA", 0);
    }

    private final int getPronunciationScore(RewardActivity activity) {
        return activity.getIntent().getIntExtra("PRONUNCIATION_SCORE_EXTRA", 0);
    }

    private final int getSmoothness(RewardActivity activity) {
        return activity.getIntent().getIntExtra(RewardActivity.SMOOTHNESS_EXTRA, 0);
    }

    private final int getIntonation(RewardActivity activity) {
        return activity.getIntent().getIntExtra(RewardActivity.INTONATION_EXTRA, 0);
    }

    private final int getFinishedEpisodesCount(RewardActivity activity) {
        return activity.getIntent().getIntExtra(RewardActivity.FINISHED_EPISODES_COUNT_EXTRA, 0);
    }

    private final int getEpisodesCount(RewardActivity activity) {
        return activity.getIntent().getIntExtra(RewardActivity.EPISODES_COUNT_EXTRA, 0);
    }

    private final boolean getIsOscarMode(RewardActivity activity) {
        return activity.getIntent().getBooleanExtra(RewardActivity.IS_OSCAR_MODE_EXTRA, false);
    }

    private final boolean getImproveEpisodesPronunciation(RewardActivity activity) {
        return activity.getIntent().getBooleanExtra("IMPROVE_EPISODES_PRONUNCIATION_EXTRA", true);
    }

    private final int getEpisodeId(RewardActivity activity) {
        return activity.getIntent().getIntExtra("EPISODE_ID_EXTRA", 0);
    }

    private final String getEpisodeName(RewardActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra("EPISODE_NAME_EXTRA");
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getCourseTitle(RewardActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(RewardActivity.COURSE_TITLE_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }
}
