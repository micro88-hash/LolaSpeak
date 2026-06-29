package com.lolaspeak.lolaspeak.modules.streakdaycompleted;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor.StreakDayCompletedInteractor;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.presenter.StreakDayCompletedPresenter;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.router.StreakDayCompletedRouter;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StreakDayCompletedConfigurator.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/StreakDayCompletedConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/activity/StreakDayCompletedActivity;", "getAchievementItem", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StreakDayCompletedConfigurator {
    public static final StreakDayCompletedConfigurator INSTANCE = new StreakDayCompletedConfigurator();

    private StreakDayCompletedConfigurator() {
    }

    public final void configure(StreakDayCompletedActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        StreakDayCompletedRouter streakDayCompletedRouter = new StreakDayCompletedRouter(new WeakReference(activity));
        StreakDayCompletedPresenter streakDayCompletedPresenter = new StreakDayCompletedPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new StreakDayCompletedInteractor(streakDayCompletedPresenter, ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), getAchievementItem(activity)), streakDayCompletedRouter);
    }

    private final StreakProgress getAchievementItem(StreakDayCompletedActivity activity) {
        return (StreakProgress) activity.getIntent().getParcelableExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA);
    }
}
