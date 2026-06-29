package com.lolaspeak.lolaspeak.modules.freespeakingreward;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity;
import com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractor;
import com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenter;
import com.lolaspeak.lolaspeak.modules.freespeakingreward.router.FreeSpeakingRewardRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingRewardConfigurator.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingreward/FreeSpeakingRewardConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/freespeakingreward/activity/FreeSpeakingRewardActivity;", "getScore", "", "getWordsSpoken", "getNativeness", "getLevel", "", "getAvailable", "", "getTotalTasks", "getCompletedTasks", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingRewardConfigurator {
    public static final FreeSpeakingRewardConfigurator INSTANCE = new FreeSpeakingRewardConfigurator();

    private FreeSpeakingRewardConfigurator() {
    }

    public final void configure(FreeSpeakingRewardActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FreeSpeakingRewardRouter freeSpeakingRewardRouter = new FreeSpeakingRewardRouter(new WeakReference(activity));
        FreeSpeakingRewardPresenter freeSpeakingRewardPresenter = new FreeSpeakingRewardPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new FreeSpeakingRewardInteractor(freeSpeakingRewardPresenter, ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), new PaywallService(NetworkApi.INSTANCE.getService()), getScore(activity), getWordsSpoken(activity), getNativeness(activity), getLevel(activity), getAvailable(activity), getTotalTasks(activity), getCompletedTasks(activity)), freeSpeakingRewardRouter);
    }

    private final int getScore(FreeSpeakingRewardActivity activity) {
        return activity.getIntent().getIntExtra("SCORE_EXTRA", 0);
    }

    private final int getWordsSpoken(FreeSpeakingRewardActivity activity) {
        return activity.getIntent().getIntExtra(FreeSpeakingRewardActivity.WORDS_SPOKEN_EXTRA, 0);
    }

    private final int getNativeness(FreeSpeakingRewardActivity activity) {
        return activity.getIntent().getIntExtra(FreeSpeakingRewardActivity.NATIVENESS_EXTRA, 0);
    }

    private final String getLevel(FreeSpeakingRewardActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(FreeSpeakingRewardActivity.LEVEL_EXTRA);
        return stringExtra == null ? "A1" : stringExtra;
    }

    private final boolean getAvailable(FreeSpeakingRewardActivity activity) {
        return activity.getIntent().getBooleanExtra(FreeSpeakingRewardActivity.AVAILABLE_EXTRA, false);
    }

    private final int getTotalTasks(FreeSpeakingRewardActivity activity) {
        return activity.getIntent().getIntExtra(FreeSpeakingRewardActivity.TOTAL_TASKS_EXTRA, 0);
    }

    private final int getCompletedTasks(FreeSpeakingRewardActivity activity) {
        return activity.getIntent().getIntExtra(FreeSpeakingRewardActivity.COMPLETED_TASKS_EXTRA, 0);
    }
}
