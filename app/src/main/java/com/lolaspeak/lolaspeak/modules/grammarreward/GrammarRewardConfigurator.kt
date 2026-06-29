package com.lolaspeak.lolaspeak.modules.grammarreward;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity;
import com.lolaspeak.lolaspeak.modules.grammarreward.interactor.GrammarRewardInteractor;
import com.lolaspeak.lolaspeak.modules.grammarreward.presenter.GrammarRewardPresenter;
import com.lolaspeak.lolaspeak.modules.grammarreward.router.GrammarRewardRouter;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarRewardConfigurator.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarreward/GrammarRewardConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/grammarreward/activity/GrammarRewardActivity;", "getQuality", "", "getNextPracticeAvailable", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarRewardConfigurator {
    public static final GrammarRewardConfigurator INSTANCE = new GrammarRewardConfigurator();

    private GrammarRewardConfigurator() {
    }

    public final void configure(GrammarRewardActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GrammarRewardRouter grammarRewardRouter = new GrammarRewardRouter(new WeakReference(activity));
        GrammarRewardPresenter grammarRewardPresenter = new GrammarRewardPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new GrammarRewardInteractor(grammarRewardPresenter, ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), getQuality(activity), getNextPracticeAvailable(activity)), grammarRewardRouter);
    }

    private final int getQuality(GrammarRewardActivity activity) {
        return activity.getIntent().getIntExtra("QUALITY_EXTRA", 0);
    }

    private final boolean getNextPracticeAvailable(GrammarRewardActivity activity) {
        return activity.getIntent().getBooleanExtra(GrammarRewardActivity.NEXT_PRACTICE_AVAILABLE_EXTRA, false);
    }
}
