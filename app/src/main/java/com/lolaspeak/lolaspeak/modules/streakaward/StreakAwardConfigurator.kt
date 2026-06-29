package com.lolaspeak.lolaspeak.modules.streakaward;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivity;
import com.lolaspeak.lolaspeak.modules.streakaward.interactor.StreakAwardInteractor;
import com.lolaspeak.lolaspeak.modules.streakaward.presenter.StreakAwardPresenter;
import com.lolaspeak.lolaspeak.modules.streakaward.router.StreakAwardRouter;
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StreakAwardConfigurator.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/streakaward/StreakAwardConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/streakaward/activity/StreakAwardActivity;", "getStreakGoal", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreaksReachedGoal;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StreakAwardConfigurator {
    public static final StreakAwardConfigurator INSTANCE = new StreakAwardConfigurator();

    private StreakAwardConfigurator() {
    }

    public final void configure(StreakAwardActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        StreakAwardRouter streakAwardRouter = new StreakAwardRouter(new WeakReference(activity));
        StreakAwardPresenter streakAwardPresenter = new StreakAwardPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new StreakAwardInteractor(streakAwardPresenter, ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), getStreakGoal(activity)), streakAwardRouter);
    }

    private final StreaksReachedGoal getStreakGoal(StreakAwardActivity activity) {
        return (StreaksReachedGoal) activity.getIntent().getParcelableExtra(StreakAwardActivity.REACHED_GOAL_EXTRA);
    }
}
